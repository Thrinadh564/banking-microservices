package com.example;

public interface AccountService {

    Account createAccount(AccountRequestDto dto);

    Account getAccount(Long id);
}