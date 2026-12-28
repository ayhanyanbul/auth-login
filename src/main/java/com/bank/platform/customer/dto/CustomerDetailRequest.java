package com.bank.platform.customer.dto;

import jakarta.validation.constraints.*;

public record CustomerDetailRequest(
        @NotBlank @Pattern(regexp = "\\d{11}") String nationalId
) {}