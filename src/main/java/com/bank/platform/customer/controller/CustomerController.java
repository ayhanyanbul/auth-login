package com.bank.platform.customer.controller;

import com.bank.platform.common.ApiResponse;
import com.bank.platform.customer.dto.CreateCustomerRequest;
import com.bank.platform.customer.dto.CustomerResponse;
import com.bank.platform.customer.service.CustomerService;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PreAuthorize("hasAuthority('CUSTOMER_MODERATE')")
    @PostMapping("/new-customer")
    public ResponseEntity<ApiResponse<CustomerResponse>> newCustomer(@Valid @RequestBody CreateCustomerRequest request) {
        CustomerResponse created = customerService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(created));
    }
}
