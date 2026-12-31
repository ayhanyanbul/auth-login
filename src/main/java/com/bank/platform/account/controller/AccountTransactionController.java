package com.bank.platform.account.controller;

import com.bank.platform.account.dto.AccountTransactionRequest;
import com.bank.platform.account.dto.AccountTransactionResponse;
import com.bank.platform.account.service.AccountTransactionService;
import com.bank.platform.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class AccountTransactionController {

    private final AccountTransactionService accountTransactionService;

    @PreAuthorize("hasAuthority('ACCOUNT_MODERATE')")
    @PostMapping("/deposit")
    public ResponseEntity<ApiResponse<AccountTransactionResponse>> deposit(@Valid @RequestBody AccountTransactionRequest request, Authentication authentication) {
        AccountTransactionResponse deposit = accountTransactionService.deposit(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(deposit));
    }

    @PreAuthorize("hasAuthority('ACCOUNT_MODERATE')")
    @PostMapping("/withdraw")
    public ResponseEntity<ApiResponse<AccountTransactionResponse>> withdraw(@Valid @RequestBody AccountTransactionRequest request, Authentication authentication) {
        AccountTransactionResponse withdraw = accountTransactionService.withdraw(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(withdraw));
    }
}