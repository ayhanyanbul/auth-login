package com.bank.platform.customer.service;

import com.bank.platform.common.error.ApiException;
import com.bank.platform.customer.error.CustomerErrorCode;
import com.bank.platform.common.PageData;
import com.bank.platform.customer.dto.CreateCustomerRequest;
import com.bank.platform.customer.dto.CustomerDetailRequest;
import com.bank.platform.customer.dto.CustomerResponse;
import com.bank.platform.customer.model.Customer;
import com.bank.platform.customer.model.CustomerStatus;
import com.bank.platform.customer.repository.CustomerRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponse create(CreateCustomerRequest request) {

        if (customerRepository.existsByNationalId(request.nationalId())) {
            throw new ApiException(CustomerErrorCode.CUSTOMER_NATIONAL_ID_IN_USE);
        }

        String email = request.email().toLowerCase(Locale.ROOT);

        if (customerRepository.existsByEmail(email)) {
            throw new ApiException(CustomerErrorCode.CUSTOMER_EMAIL_IN_USE);
        }

        Customer customer = Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(email)
                .phone(request.phone())
                .birthDate(request.birthDate())
                .nationalId(request.nationalId())
                .status(CustomerStatus.ACTIVE)
                .build();
        return CustomerResponse.from(customerRepository.save(customer));
    }

    public PageData<CustomerResponse> getAllCustomers(Pageable pageable) {
        return PageData.from(customerRepository.findAll(pageable).map(CustomerResponse::from));
    }

    public CustomerResponse detail(@Valid CustomerDetailRequest request) {
        return customerRepository.findByNationalId(request.nationalId())
                .map(CustomerResponse::from).orElseThrow(() -> new ApiException(CustomerErrorCode.CUSTOMER_NOT_FOUND));
    }
}
