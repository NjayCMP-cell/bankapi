package com.nelson.bankapi.repository;

import com.nelson.bankapi.model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
    List<BankAccount> findByUsername(String username);
    Optional<BankAccount> findByIdAndUsername(String id, String username);
}
