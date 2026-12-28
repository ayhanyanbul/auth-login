package com.bank.platform.auth.error;

import com.bank.platform.common.error.ErrorCode;
import org.springframework.http.HttpStatus;

public enum AuthErrorCode implements ErrorCode {

    INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED, "auth.invalidCredentials"),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "auth.unauthorized"),
    FORBIDDEN(HttpStatus.FORBIDDEN, "auth.forbidden");

    private final HttpStatus status;
    private final String messageKey;

    AuthErrorCode(HttpStatus status, String messageKey) {
        this.status = status;
        this.messageKey = messageKey;
    }

    @Override
    public HttpStatus status() { return status; }

    @Override
    public String messageKey() { return messageKey; }
}
