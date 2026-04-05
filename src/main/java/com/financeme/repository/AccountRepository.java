package com.financeme.repository;

import com.financeme.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for Account entity.
 * Provides built-in CRUD + custom queries.
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByEmail(String email);

    List<Account> findByAccountType(String accountType);

    List<Account> findByIsActiveTrue();

    @Query("SELECT a FROM Account a WHERE a.policyType = :policyType AND a.isActive = true")
    List<Account> findActiveAccountsByPolicyType(String policyType);

    boolean existsByEmail(String email);
}