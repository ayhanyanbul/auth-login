package com.bank.platform.customer.dto;

import com.bank.platform.common.validation.AlphabeticText;
import com.bank.platform.common.validation.ValidEmail;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateCustomerRequest(
        @NotBlank @Pattern(regexp = "\\d{11}") String nationalId,
        @NotBlank @AlphabeticText @Size(max = 100) String firstName,
        @NotBlank @AlphabeticText @Size(max = 100) String lastName,
        @NotBlank @ValidEmail String email,
        @Size(max = 20) String phone,
        @NotNull @Past  LocalDate  birthDate
) {}