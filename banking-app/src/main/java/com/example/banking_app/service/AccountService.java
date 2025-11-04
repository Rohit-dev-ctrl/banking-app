package com.example.banking_app.service;

import com.example.banking_app.Dto.AccountDto;

import java.util.List;

public interface AccountService {

     AccountDto createAccount(AccountDto accountDto);

     AccountDto getAccountById(Long id);

     AccountDto deposite(Long id,double amount);

     AccountDto withdraw(Long id,double amount);

     List<AccountDto> getAllAccount();

     void deleteById(Long id);
}
