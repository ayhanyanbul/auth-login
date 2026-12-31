package com.bank.platform.account.service;

import com.bank.platform.account.dto.AccountTransactionRequest;
import com.bank.platform.account.dto.AccountTransactionResponse;
import com.bank.platform.account.error.AccountErrorCode;
import com.bank.platform.account.model.Account;
import com.bank.platform.account.model.AccountStatus;
import com.bank.platform.account.model.AccountTransaction;
import com.bank.platform.account.model.TransactionType;
import com.bank.platform.account.repository.AccountRepository;
import com.bank.platform.account.repository.AccountTransactionRepository;
import com.bank.platform.common.error.ApiException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class AccountTransactionService {

    private final AccountTransactionRepository accountTransactionRepository;
    private final AccountRepository accountRepository;

    @Transactional
    public AccountTransactionResponse deposit(AccountTransactionRequest request, String username) {
        Account account = findActiveAccount(request.iban());
        account.setBalance(account.getBalance().add(request.amount()));
        return record(account, TransactionType.DEPOSIT, request, username);
    }

    @Transactional
    public AccountTransactionResponse withdraw(AccountTransactionRequest request, String username) {
        Account account = findActiveAccount(request.iban());
        if(request.amount().compareTo(account.getBalance()) > 0){
            throw new ApiException(AccountErrorCode.INSUFFICIENT_BALANCE);
        }
        account.setBalance(account.getBalance().subtract(request.amount()));
        return record(account, TransactionType.WITHDRAWAL, request, username);
    }

    private Account findActiveAccount(String iban) {
        Account account = accountRepository.findByIban(iban).orElseThrow(() -> new ApiException(AccountErrorCode.ACCOUNT_NOT_FOUND));
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new ApiException(AccountErrorCode.ACCOUNT_NOT_ACTIVE);
        }
        return account;
    }

    private AccountTransactionResponse record(Account account, TransactionType type, AccountTransactionRequest request, String username) {
        AccountTransaction tx = AccountTransaction.builder()
                .accountId(account.getId())
                .type(type)
                .amount(request.amount())
                .balanceAfter(account.getBalance())
                .description(request.description())
                .createdBy(username)
                .build();
        return AccountTransactionResponse.from(accountTransactionRepository.saveAndFlush(tx));
    }

}
