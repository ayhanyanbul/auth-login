package com.bank.platform.account.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record AccountListRequest(
        @NotBlank @Pattern(regexp = "\\d{11}") String nationalId)
{}
