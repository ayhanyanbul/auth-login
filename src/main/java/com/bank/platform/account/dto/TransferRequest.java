package com.bank.platform.account.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public record TransferRequest(
        @NotBlank String fromIban,
        @NotBlank String toIban,
        @NotNull @Positive @Digits(integer = 15, fraction = 2) BigDecimal amount,
        @Size(max = 255) String description) {
}