package com.bank.platform.access.dto;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;
import java.util.UUID;

public record PermissionRequest(
        @NotNull  UUID roleId,
        @NotEmpty Set<String> permissions
) {
}
