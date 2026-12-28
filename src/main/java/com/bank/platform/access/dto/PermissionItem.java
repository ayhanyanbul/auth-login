package com.bank.platform.access.dto;

import com.bank.platform.access.model.Permission;

import java.util.UUID;

public record PermissionItem(UUID id, String name) {
    public static PermissionItem from(Permission permission) {
        return new PermissionItem(permission.getId(), permission.getName());
    }
}