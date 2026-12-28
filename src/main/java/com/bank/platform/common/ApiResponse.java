package com.bank.platform.common;

import com.bank.platform.common.error.ApiError;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        int status,
        String message,
        T data,
        List<ApiError> errors,
        Instant timestamp
) {

    public static final String DEFAULT_MESSAGE = "common.success";

    public static <T> ApiResponse<T> ok(T data) {
        return ok(DEFAULT_MESSAGE, data);
    }

    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, 200, message, data, null, Instant.now());
    }

    public static <T> ApiResponse<T> created(T data) {
        return new ApiResponse<>(true, 201, "common.created", data, null, Instant.now());
    }

    public static <T> ApiResponse<T> error(int status, List<ApiError> errors) {
        return new ApiResponse<>(false, status, null, null, errors, Instant.now());
    }

    public ApiResponse<T> withMessage(String newMessage) {
        return new ApiResponse<>(success, status, newMessage, data, errors, timestamp);
    }
}
