package com.bank.platform.account.controller;

import com.bank.platform.account.dto.AccountListRequest;
import com.bank.platform.account.dto.AccountResponse;
import com.bank.platform.account.dto.CreateAccountRequest;
import com.bank.platform.account.service.AccountService;
import com.bank.platform.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PreAuthorize("hasAuthority('ACCOUNT_MODERATE')")
    @PostMapping("/new-account")
    public ResponseEntity<ApiResponse<AccountResponse>> create(@Valid @RequestBody CreateAccountRequest request){
        AccountResponse created = accountService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(created));
    }

    @PreAuthorize("hasAuthority('ACCOUNT_VIEW')")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<AccountResponse>>> list(@Valid @RequestBody AccountListRequest request) {
        List<AccountResponse> accounts = accountService.list(request);
        return ResponseEntity.ok(ApiResponse.ok("account.accountsListed", accounts));
    }
}
