package com.bank.platform.account.controller;

import com.bank.platform.account.dto.TransferRequest;
import com.bank.platform.account.dto.TransferResponse;
import com.bank.platform.account.service.TransferService;
import com.bank.platform.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PreAuthorize("hasAuthority('ACCOUNT_MODERATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<TransferResponse>> transfer(@RequestHeader("Idempotency-Key") String idempotencyKey, @Valid @RequestBody TransferRequest request, Authentication authentication) {
        TransferResponse transfer = transferService.transfer(request, idempotencyKey, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(transfer));
    }
}