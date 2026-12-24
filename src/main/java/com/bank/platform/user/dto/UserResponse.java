package com.bank.platform.user.dto;

import com.bank.platform.user.model.User;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String firstName,
        String lastName
) {
    public static UserResponse from(User user){
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName()
        );
    }
}
