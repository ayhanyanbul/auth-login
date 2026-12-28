package com.bank.platform.user.error;

import com.bank.platform.common.error.ErrorCode;
import org.springframework.http.HttpStatus;

public enum UserErrorCode implements ErrorCode {

    USERNAME_IN_USE(HttpStatus.CONFLICT, "user.usernameInUse"),
    USER_EMAIL_IN_USE(HttpStatus.CONFLICT, "user.emailInUse");

    private final HttpStatus status;
    private final String messageKey;

    UserErrorCode(HttpStatus status, String messageKey) {
        this.status = status;
        this.messageKey = messageKey;
    }

    @Override
    public HttpStatus status() { return status; }

    @Override
    public String messageKey() { return messageKey; }
}
