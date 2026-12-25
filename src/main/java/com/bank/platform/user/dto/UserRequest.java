package com.bank.platform.user.dto;

import com.bank.platform.common.validation.AlphabeticText;
import com.bank.platform.common.validation.ValidEmail;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record UserRequest(

        @NotBlank @Size(max = 50) String username,
        @NotBlank @AlphabeticText @Size(max = 100) String firstName,
        @NotBlank @AlphabeticText @Size(max = 100) String lastName,
        @NotBlank @ValidEmail String email,
        @NotEmpty Set<String> roles,
        @NotBlank @Size(min = 8, max = 72) String password
) {
}
