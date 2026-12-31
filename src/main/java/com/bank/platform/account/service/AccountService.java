package com.bank.platform.account.service;

import com.bank.platform.account.dto.AccountListRequest;
import com.bank.platform.account.dto.AccountResponse;
import com.bank.platform.account.dto.CreateAccountRequest;
import com.bank.platform.account.model.Account;
import com.bank.platform.account.model.AccountStatus;
import com.bank.platform.account.repository.AccountRepository;
import com.bank.platform.common.error.ApiException;
import com.bank.platform.customer.error.CustomerErrorCode;
import com.bank.platform.customer.model.Customer;
import com.bank.platform.customer.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final IbanGenerator ibanGenerator;

    public AccountResponse create(CreateAccountRequest request){

        Customer customer = findCustomer(request.nationalId());

        Account account = Account.builder()
                .customerId(customer.getId())
                .iban(newIban())
                .currency(request.currency())
                .status(AccountStatus.ACTIVE)
                .build();

        return AccountResponse.from(accountRepository.save(account));
    }

    public List<AccountResponse> list(AccountListRequest request){
        Customer customer = findCustomer(request.nationalId());
        return accountRepository.findByCustomerId(customer.getId()).stream()
                .map(AccountResponse::from)
                .toList();
    }

    private Customer findCustomer(String nationalId) {
        return customerRepository.findByNationalId(nationalId).orElseThrow(() -> new ApiException(CustomerErrorCode.CUSTOMER_NOT_FOUND));
    }

    private String newIban() {
        String iban = ibanGenerator.generate();
        while (accountRepository.existsByIban(iban)) {
            iban = ibanGenerator.generate();
        }
        return iban;
    }
}
