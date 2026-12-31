package com.bank.platform.account.service;

import com.bank.platform.account.dto.TransferRequest;
import com.bank.platform.account.dto.TransferResponse;
import com.bank.platform.account.error.AccountErrorCode;
import com.bank.platform.account.model.*;
import com.bank.platform.account.repository.AccountRepository;
import com.bank.platform.account.repository.AccountTransactionRepository;
import com.bank.platform.account.repository.TransferRepository;
import com.bank.platform.common.error.ApiException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@AllArgsConstructor
public class TransferService {

    private final TransferRepository transferRepository;
    private final AccountRepository accountRepository;
    private final AccountTransactionRepository accountTransactionRepository;

    @Transactional
    public TransferResponse transfer(TransferRequest request, String idempotencyKey, String username) {

        if (request.fromIban().equals(request.toIban())) {
            throw new ApiException(AccountErrorCode.SAME_ACCOUNT_TRANSFER);
        }

        Account from = findAccount(request.fromIban());
        Account to = findAccount(request.toIban());

        Optional<Transfer> previous = transferRepository.findByIdempotencyKey(idempotencyKey);

        if (previous.isPresent()) {
            Transfer t = previous.get();
            boolean sameRequest = t.getFromAccountId().equals(from.getId())
                    && t.getToAccountId().equals(to.getId())
                    && t.getAmount().compareTo(request.amount()) == 0;
            if (!sameRequest) {
                throw new ApiException(AccountErrorCode.IDEMPOTENCY_KEY_REUSED);
            }
            return TransferResponse.from(t);
        }

        if (from.getStatus() != AccountStatus.ACTIVE || to.getStatus() != AccountStatus.ACTIVE) {
            throw new ApiException(AccountErrorCode.ACCOUNT_NOT_ACTIVE);
        }
        if (from.getCurrency() != to.getCurrency()) {
            throw new ApiException(AccountErrorCode.CURRENCY_MISMATCH);
        }
        if (request.amount().compareTo(from.getBalance()) > 0) {
            throw new ApiException(AccountErrorCode.INSUFFICIENT_BALANCE);
        }

        from.setBalance(from.getBalance().subtract(request.amount()));

        to.setBalance(to.getBalance().add(request.amount()));

        Transfer transfer = transferRepository.saveAndFlush(Transfer.builder()
                .idempotencyKey(idempotencyKey)
                .fromAccountId(from.getId())
                .toAccountId(to.getId())
                .amount(request.amount())
                .currency(from.getCurrency())
                .description(request.description())
                .createdBy(username)
                .build());

        accountTransactionRepository.save(movement(from, TransactionType.TRANSFER_OUT, transfer));
        accountTransactionRepository.save(movement(to, TransactionType.TRANSFER_IN, transfer));

        return TransferResponse.from(transfer);
    }

    private Account findAccount(String iban) {
        return accountRepository.findByIban(iban).orElseThrow(() -> new ApiException(AccountErrorCode.ACCOUNT_NOT_FOUND));
    }

    private AccountTransaction movement(Account account, TransactionType type, Transfer transfer) {
        return AccountTransaction.builder()
                .accountId(account.getId())
                .transferId(transfer.getId())
                .type(type)
                .amount(transfer.getAmount())
                .balanceAfter(account.getBalance())
                .description(transfer.getDescription())
                .createdBy(transfer.getCreatedBy())
                .build();
    }
}
