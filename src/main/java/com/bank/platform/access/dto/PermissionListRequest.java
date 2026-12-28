package com.bank.platform.access.dto;

import com.bank.platform.common.PaginationRequest;
import jakarta.validation.Valid;

public record PermissionListRequest(
        @Valid PaginationRequest pagination
) {
}
