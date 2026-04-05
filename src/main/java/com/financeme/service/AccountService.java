package com.financeme.service;

import com.financeme.exception.AccountAlreadyExistsException;
import com.financeme.exception.AccountNotFoundException;
import com.financeme.model.Account;
import com.financeme.repository.AccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccountService {

    private static final Logger log = LoggerFactory.getLogger(AccountService.class);

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Account createAccount(Account account) {
        log.info("Creating account for: {}", account.getEmail());
        if (accountRepository.existsByEmail(account.getEmail())) {
            throw new AccountAlreadyExistsException(
                "Account with email " + account.getEmail() + " already exists"
            );
        }
        Account saved = accountRepository.save(account);
        log.info("Account created with ID: {}", saved.getAccountNo());
        return saved;
    }

    @Transactional
    public Account updateAccount(Long accountNo, Account updatedData) {
        log.info("Updating account: {}", accountNo);
        Account existing = accountRepository.findById(accountNo)
            .orElseThrow(() -> new AccountNotFoundException(
                "Account not found with account number: " + accountNo
            ));
        existing.setHolderName(updatedData.getHolderName());
        existing.setAccountType(updatedData.getAccountType());
        existing.setBalance(updatedData.getBalance());
        existing.setPolicyType(updatedData.getPolicyType());
        existing.setPhone(updatedData.getPhone());
        existing.setIsActive(updatedData.getIsActive());
        Account updated = accountRepository.save(existing);
        log.info("Account {} updated", accountNo);
        return updated;
    }

    @Transactional(readOnly = true)
    public Account viewPolicy(Long accountNo) {
        log.info("Fetching policy for account: {}", accountNo);
        return accountRepository.findById(accountNo)
            .orElseThrow(() -> new AccountNotFoundException(
                "No policy found for account number: " + accountNo
            ));
    }

    @Transactional
    public void deletePolicy(Long accountNo) {
        log.info("Deleting policy for account: {}", accountNo);
        Account account = accountRepository.findById(accountNo)
            .orElseThrow(() -> new AccountNotFoundException(
                "No policy found for account number: " + accountNo
            ));
        account.setIsActive(false);
        accountRepository.save(account);
        log.info("Policy for account {} deactivated", accountNo);
    }

    @Transactional(readOnly = true)
    public List<Account> getAllActiveAccounts() {
        return accountRepository.findByIsActiveTrue();
    }
}