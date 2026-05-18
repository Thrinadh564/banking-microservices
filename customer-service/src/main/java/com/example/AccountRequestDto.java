package com.example;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequestDto {

    @NotNull
    private Long customerId;

    @NotBlank
    private String accountType;

    @NotNull
    private Double initialDeposit;
}