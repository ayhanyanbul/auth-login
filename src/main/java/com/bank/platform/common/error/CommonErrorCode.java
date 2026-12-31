package com.bank.platform.common.error;

import com.bank.platform.common.error.ErrorCode;
import org.springframework.http.HttpStatus;

public enum CommonErrorCode implements ErrorCode {

    CONCURRENT_MODIFICATION(HttpStatus.CONFLICT, "common.concurrentModification"),
    REQUEST_BODY_INVALID(HttpStatus.BAD_REQUEST, "common.bodyInvalid"),
    REQUEST_INVALID(HttpStatus.BAD_REQUEST, "common.requestInvalid"),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "common.notFound"),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "common.methodNotAllowed"),
    UNSUPPORTED_MEDIA_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "common.unsupportedMediaType"),
    DATA_CONFLICT(HttpStatus.CONFLICT, "common.dataConflict"),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "common.internalError");

    private final HttpStatus status;
    private final String messageKey;

    CommonErrorCode(HttpStatus status, String messageKey) {
        this.status = status;
        this.messageKey = messageKey;
    }

    @Override
    public HttpStatus status() { return status; }

    @Override
    public String messageKey() { return messageKey; }
}
