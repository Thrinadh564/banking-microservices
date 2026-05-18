package com.example;


import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    @Override
    public Account createAccount(AccountRequestDto dto) {

        log.info("Creating account for customer {}", dto.getCustomerId());

        String accountNumber = "ACC" + System.currentTimeMillis();

        Account account = Account.builder()
                .customerId(dto.getCustomerId())
                .accountNumber(accountNumber)
                .accountType(dto.getAccountType())
                .balance(dto.getInitialDeposit())
                .status(AppConstants.ACTIVE)
                .build();

        return repository.save(account);
    }

    @Override
    public Account getAccount(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));
    }
}
