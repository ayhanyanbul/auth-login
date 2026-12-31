package com.bank.platform.account.repository;

import com.bank.platform.account.model.Account;
import com.bank.platform.account.model.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AccountTransactionRepository extends JpaRepository<AccountTransaction, UUID> {
}
