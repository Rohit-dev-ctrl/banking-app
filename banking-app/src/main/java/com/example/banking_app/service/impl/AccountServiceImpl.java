package com.example.banking_app.service.impl;

import com.example.banking_app.Dto.AccountDto;
import com.example.banking_app.entity.Account;
import com.example.banking_app.repository.AccountRepository;
import com.example.banking_app.service.AccountService;
import com.example.banking_app.mapper.AccountMapper;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account  = AccountMapper.mapToAccount(accountDto);
        account.setAccountNumber("ACCT-" + System.currentTimeMillis());
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account = accountRepository.findById(id).orElseThrow(()->new RuntimeException("Account not found"));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposite(Long id, double amount) {
        Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account not found"));
        double total = account.getBalance() + amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);

    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account = accountRepository.findById(id).orElseThrow(()->new RuntimeException("Account not found"));

        double total = account.getBalance() - amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccount() {
        List<Account> accounts = accountRepository.findAll(); // findAll gives List<Account>
        return accounts.stream()
                .map(AccountMapper::mapToAccountDto) // convert each Account → AccountDto
                .toList(); // collect into List<AccountDto>
    }

    @Override
    public void deleteById(Long id) {
        Account account = accountRepository.findById(id).orElseThrow(()->new RuntimeException("Account not found"));
        accountRepository.deleteById(id);
    }


}
