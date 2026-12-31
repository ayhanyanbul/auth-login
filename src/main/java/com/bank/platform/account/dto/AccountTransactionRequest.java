package com.bank.platform.account.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record AccountTransactionRequest(
        @NotBlank String iban,
        @NotNull @Positive @Digits(integer = 15, fraction = 2) BigDecimal amount,
        @Size(max = 255) String description) {
}