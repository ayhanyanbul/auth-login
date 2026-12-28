package com.bank.platform.access.dto;

import com.bank.platform.access.model.Permission;
import com.bank.platform.access.model.Role;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public record PermissionResponse(
        UUID id,
        Set<String> permissions
) {
    public static PermissionResponse from(Role role) {
        return new PermissionResponse(
                role.getId(),
                role.getPermissions().stream().map(Permission::getName).collect(Collectors.toSet())
        );
    }
}
