package com.financeme.controller;

import com.financeme.exception.AccountNotFoundException;
import com.financeme.model.Account;
import com.financeme.service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AccountControllerTest {

    @Mock
    private AccountService accountService;

    @InjectMocks
    private AccountController accountController;

    private Account testAccount;

    @BeforeEach
    void setUp() {
        testAccount = new Account();
        testAccount.setAccountNo(1L);
        testAccount.setHolderName("Test User");
        testAccount.setAccountType("SAVINGS");
        testAccount.setBalance(new BigDecimal("10000.00"));
        testAccount.setPolicyType("STANDARD");
        testAccount.setEmail("test@financeme.com");
        testAccount.setPhone("9876543210");
        testAccount.setIsActive(true);
    }

    @Test
    void createAccount_validRequest_returns201() {
        when(accountService.createAccount(any(Account.class))).thenReturn(testAccount);

        ResponseEntity<Map<String, Object>> response = accountController.createAccount(testAccount);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("success", response.getBody().get("status"));
        assertEquals(1L, response.getBody().get("accountNo"));
    }

    @Test
    void createAccount_returnsAccountData() {
        when(accountService.createAccount(any(Account.class))).thenReturn(testAccount);

        ResponseEntity<Map<String, Object>> response = accountController.createAccount(testAccount);

        assertNotNull(response.getBody().get("data"));
        assertEquals("success", response.getBody().get("status"));
    }

    @Test
    void updateAccount_validRequest_returns200() {
        when(accountService.updateAccount(eq(1L), any(Account.class))).thenReturn(testAccount);

        ResponseEntity<Map<String, Object>> response = accountController.updateAccount(1L, testAccount);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("success", response.getBody().get("status"));
        assertEquals("Account updated successfully", response.getBody().get("message"));
    }

    @Test
    void updateAccount_invalidId_returns404() {
        when(accountService.updateAccount(eq(999L), any(Account.class)))
            .thenThrow(new AccountNotFoundException("Account not found with account number: 999"));

        assertThrows(AccountNotFoundException.class, () -> {
            accountController.updateAccount(999L, testAccount);
        });
    }

    @Test
    void viewPolicy_validAccountNo_returns200() {
        when(accountService.viewPolicy(1L)).thenReturn(testAccount);

        ResponseEntity<Map<String, Object>> response = accountController.viewPolicy(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("success", response.getBody().get("status"));
        assertEquals(1L, response.getBody().get("accountNo"));
    }

    @Test
    void viewPolicy_invalidAccountNo_returns404() {
        when(accountService.viewPolicy(999L))
            .thenThrow(new AccountNotFoundException("No policy found for account number: 999"));

        assertThrows(AccountNotFoundException.class, () -> {
            accountController.viewPolicy(999L);
        });
    }

    @Test
    void deletePolicy_validAccountNo_returns200() {
        doNothing().when(accountService).deletePolicy(1L);

        ResponseEntity<Map<String, Object>> response = accountController.deletePolicy(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("success", response.getBody().get("status"));
        verify(accountService, times(1)).deletePolicy(1L);
    }

    @Test
    void deletePolicy_invalidAccountNo_throws404() {
        doThrow(new AccountNotFoundException("No policy found for account number: 999"))
            .when(accountService).deletePolicy(999L);

        assertThrows(AccountNotFoundException.class, () -> {
            accountController.deletePolicy(999L);
        });
    }

    @Test
    void healthCheck_returns200() {
        ResponseEntity<Map<String, String>> response = accountController.healthCheck();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("UP", response.getBody().get("status"));
        assertEquals("FinanceMe Banking Microservice", response.getBody().get("service"));
    }

    @Test
    void createAccount_messageIsCorrect() {
        when(accountService.createAccount(any(Account.class))).thenReturn(testAccount);

        ResponseEntity<Map<String, Object>> response = accountController.createAccount(testAccount);

        assertEquals("Account created successfully", response.getBody().get("message"));
    }
}