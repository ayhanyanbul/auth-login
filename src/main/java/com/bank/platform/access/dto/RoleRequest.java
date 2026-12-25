package com.bank.platform.access.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RoleRequest(
        @NotBlank @Size(max = 100) @Pattern(regexp = "^ROLE_[A-Z0-9_]+$") String name
) {
}
