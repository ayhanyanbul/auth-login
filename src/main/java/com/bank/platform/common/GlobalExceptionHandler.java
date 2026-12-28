package com.bank.platform.common;

import com.bank.platform.common.error.ApiError;
import com.bank.platform.common.error.ApiException;
import com.bank.platform.common.error.CommonErrorCode;
import com.bank.platform.common.error.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Comparator;
import java.util.List;

/**
 * Bütün hata cevapları buradan çıkar. Spring MVC'nin kendi hataları (404, 405, 415...) da
 * {@link ResponseEntityExceptionHandler} üzerinden aynı formata çevrilir.
 */
@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private final Messages messages;

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<Object> handleApi(ApiException ex) {
        return respond(ex.getErrorCode(), ex.getArgs());
    }

    // Kontrol ile kayıt arasında başka bir istek aynı değeri yazarsa unique kısıtı devreye girer.
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleDataIntegrity(DataIntegrityViolationException ex) {
        log.warn("Veritabanı kısıtı ihlali", ex);
        return respond(CommonErrorCode.DATA_CONFLICT);
    }

    // 401/403 SecurityErrorHandler'ın işi; aşağıdaki genel yakalayıcı bunları 500'e çevirmesin.
    @ExceptionHandler({AccessDeniedException.class, AuthenticationException.class})
    public void rethrowSecurity(RuntimeException ex) {
        throw ex;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpected(Exception ex) {
        log.error("Beklenmeyen hata", ex);
        return respond(CommonErrorCode.INTERNAL_ERROR);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        List<ApiError> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> new ApiError(toCode(error.getCode()), error.getField(), error.getDefaultMessage()))
                .sorted(Comparator.comparing(ApiError::field).thenComparing(ApiError::code))
                .toList();
        return ResponseEntity.status(status).body(ApiResponse.error(status.value(), errors));
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        return respond(CommonErrorCode.REQUEST_BODY_INVALID);
    }

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(
            Exception ex, Object body, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        CommonErrorCode code = switch (status.value()) {
            case 404 -> CommonErrorCode.RESOURCE_NOT_FOUND;
            case 405 -> CommonErrorCode.METHOD_NOT_ALLOWED;
            case 415 -> CommonErrorCode.UNSUPPORTED_MEDIA_TYPE;
            default -> status.is5xxServerError() ? CommonErrorCode.INTERNAL_ERROR : CommonErrorCode.REQUEST_INVALID;
        };
        if (status.is5xxServerError()) {
            log.error("Beklenmeyen hata", ex);
        }
        ApiError error = ApiError.of(code, messages.get(code.messageKey()));
        return ResponseEntity.status(status).headers(headers).body(ApiResponse.error(status.value(), List.of(error)));
    }

    private ResponseEntity<Object> respond(ErrorCode code, Object... args) {
        ApiError error = ApiError.of(code, messages.get(code.messageKey(), args));
        return ResponseEntity.status(code.status()).body(ApiResponse.error(code.status().value(), List.of(error)));
    }

    /** Anotasyon adını koda çevirir: NotBlank -> NOT_BLANK, ValidEmail -> VALID_EMAIL. */
    private static String toCode(String annotation) {
        return annotation.replaceAll("(?<=[a-z0-9])(?=[A-Z])", "_").toUpperCase(java.util.Locale.ROOT);
    }
}
