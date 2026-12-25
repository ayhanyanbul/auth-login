package com.bank.platform.access.dto;

import com.bank.platform.access.model.Role;

import java.util.UUID;

public record RoleResponse(
        UUID id,
        String name
) {
    public static RoleResponse from(Role role){
        return new RoleResponse(
            role.getId(),
            role.getName()
        );
    }
}
