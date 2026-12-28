package com.bank.platform.customer.dto;

import com.bank.platform.common.PaginationRequest;
import jakarta.validation.Valid;

public record CustomerListRequest(
        @Valid PaginationRequest pagination
) {
}
