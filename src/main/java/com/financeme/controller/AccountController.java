package com.financeme.controller;

import com.financeme.model.Account;
import com.financeme.service.AccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
public class AccountController {

    private static final Logger log = LoggerFactory.getLogger(AccountController.class);

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/createAccount")
    public ResponseEntity<Map<String, Object>> createAccount(
            @Valid @RequestBody Account account) {
        log.info("POST /createAccount");
        Account created = accountService.createAccount(account);
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Account created successfully");
        response.put("accountNo", created.getAccountNo());
        response.put("data", created);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/updateAccount/{accountNo}")
    public ResponseEntity<Map<String, Object>> updateAccount(
            @PathVariable Long accountNo,
            @Valid @RequestBody Account account) {
        log.info("PUT /updateAccount/{}", accountNo);
        Account updated = accountService.updateAccount(accountNo, account);
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Account updated successfully");
        response.put("data", updated);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/viewPolicy/{accountNo}")
    public ResponseEntity<Map<String, Object>> viewPolicy(
            @PathVariable Long accountNo) {
        log.info("GET /viewPolicy/{}", accountNo);
        Account account = accountService.viewPolicy(accountNo);
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("accountNo", accountNo);
        response.put("data", account);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deletePolicy/{accountNo}")
    public ResponseEntity<Map<String, Object>> deletePolicy(
            @PathVariable Long accountNo) {
        log.info("DELETE /deletePolicy/{}", accountNo);
        accountService.deletePolicy(accountNo);
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Policy for account " + accountNo + " deleted successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "FinanceMe Banking Microservice");
        response.put("version", "1.0.0");
        return ResponseEntity.ok(response);
    }
}