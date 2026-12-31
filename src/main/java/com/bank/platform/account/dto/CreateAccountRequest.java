package com.bank.platform.account.dto;

import com.bank.platform.account.model.CurrencyCode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateAccountRequest(
        @NotBlank @Pattern(regexp = "\\d{11}") String nationalId,
        @NotNull CurrencyCode currency
) {
}
