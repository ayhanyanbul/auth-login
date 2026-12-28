package com.bank.platform.common;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * Tum listeleme isteklerinde ortak sayfalama bilgisi.
 * number 1'den baslar (Spring'in Pageable'i 0'dan baslar, cevirme burada yapilir).
 */
public record PaginationRequest(
        @Min(value = 1, message = "{validation.page.numberMin}") Integer number,
        @Min(value = 1, message = "{validation.page.sizeMin}")
        @Max(value = 100, message = "{validation.page.sizeMax}") Integer size
) {
    public static final int DEFAULT_NUMBER = 1;
    public static final int DEFAULT_SIZE = 10;

    /** request null ise veya alanlar bossa varsayilanlarla Pageable uretir. */
    public static Pageable toPageable(PaginationRequest request, Sort sort) {
        int number = request == null || request.number() == null ? DEFAULT_NUMBER : request.number();
        int size = request == null || request.size() == null ? DEFAULT_SIZE : request.size();
        return PageRequest.of(number - 1, size, sort);
    }
}
