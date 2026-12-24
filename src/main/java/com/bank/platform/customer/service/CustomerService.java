package com.bank.platform.customer.service;

import com.bank.platform.common.ConflictException;
import com.bank.platform.customer.dto.CreateCustomerRequest;
import com.bank.platform.customer.dto.CustomerResponse;
import com.bank.platform.customer.model.Customer;
import com.bank.platform.customer.model.CustomerStatus;
import com.bank.platform.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponse create(CreateCustomerRequest request) {

        if (customerRepository.existsByNationalId(request.nationalId())) {
            throw new ConflictException("customer.nationalIdExists");
        }

        String email = request.email().toLowerCase(Locale.ROOT);

        if (customerRepository.existsByEmail(email)) {
            throw new ConflictException("customer.emailExists");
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
}
