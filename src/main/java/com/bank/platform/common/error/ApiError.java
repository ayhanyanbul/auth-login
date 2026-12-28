package com.bank.platform.common.error;

import com.fasterxml.jackson.annotation.JsonInclude;

/** {@code field} yalnızca doğrulama hatalarında doludur. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiError(String code, String field, String message) {

    public static ApiError of(ErrorCode errorCode, String message) {
        return new ApiError(errorCode.name(), null, message);
    }
}
