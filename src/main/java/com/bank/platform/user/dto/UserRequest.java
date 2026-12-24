package com.bank.platform.user.dto;

import com.bank.platform.common.validation.AlphabeticText;
import com.bank.platform.common.validation.ValidEmail;
import com.bank.platform.user.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotBlank @Size(max = 50) String username,
        @NotBlank @AlphabeticText @Size(max = 100) String firstName,
        @NotBlank @AlphabeticText @Size(max = 100) String lastName,
        @NotBlank @ValidEmail String email,
        @NotBlank @Size(min = 8, max = 72) String password,
        @NotNull Role role
) {
}
