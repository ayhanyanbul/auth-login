package com.bank.platform.account.repository;

import com.bank.platform.account.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
    boolean existsByIban(String iban);
    List<Account> findByCustomerId(UUID customerId);
    Optional<Account> findByIban(String iban);
}
