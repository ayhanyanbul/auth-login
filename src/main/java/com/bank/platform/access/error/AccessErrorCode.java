package com.bank.platform.access.error;

import com.bank.platform.common.error.ErrorCode;
import org.springframework.http.HttpStatus;

public enum AccessErrorCode implements ErrorCode {

    ROLE_NAME_IN_USE(HttpStatus.CONFLICT, "role.nameInUse"),
    ROLE_NOT_FOUND(HttpStatus.NOT_FOUND, "role.notFound"),
    ROLE_PROTECTED(HttpStatus.CONFLICT, "role.adminProtected"),
    PERMISSION_NOT_FOUND(HttpStatus.NOT_FOUND, "permission.notFound");

    private final HttpStatus status;
    private final String messageKey;

    AccessErrorCode(HttpStatus status, String messageKey) {
        this.status = status;
        this.messageKey = messageKey;
    }

    @Override
    public HttpStatus status() { return status; }

    @Override
    public String messageKey() { return messageKey; }
}
