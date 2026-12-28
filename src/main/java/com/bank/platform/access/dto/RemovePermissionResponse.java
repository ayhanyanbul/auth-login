package com.bank.platform.access.dto;

import com.bank.platform.access.model.Permission;
import com.bank.platform.access.model.Role;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public record RemovePermissionResponse(
        UUID id
) {
    public static RemovePermissionResponse from(Permission permission) {
        return new RemovePermissionResponse(
                permission.getId()
        );
    }
}
