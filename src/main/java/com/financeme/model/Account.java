package com.financeme.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_no")
    private Long accountNo;

    @NotBlank(message = "Account holder name is required")
    @Column(name = "holder_name", nullable = false)
    private String holderName;

    @NotBlank(message = "Account type is required")
    @Column(name = "account_type", nullable = false)
    private String accountType;

    @NotNull(message = "Balance is required")
    @Column(name = "balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal balance;

    @NotBlank(message = "Policy type is required")
    @Column(name = "policy_type", nullable = false)
    private String policyType;

    @Email(message = "Valid email is required")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "phone", nullable = false)
    private String phone;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ── Getters ──────────────────────────────────────────
    public Long getAccountNo()       { return accountNo; }
    public String getHolderName()    { return holderName; }
    public String getAccountType()   { return accountType; }
    public BigDecimal getBalance()   { return balance; }
    public String getPolicyType()    { return policyType; }
    public String getEmail()         { return email; }
    public String getPhone()         { return phone; }
    public Boolean getIsActive()     { return isActive; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    // ── Setters ──────────────────────────────────────────
    public void setAccountNo(Long accountNo)          { this.accountNo = accountNo; }
    public void setHolderName(String holderName)      { this.holderName = holderName; }
    public void setAccountType(String accountType)    { this.accountType = accountType; }
    public void setBalance(BigDecimal balance)        { this.balance = balance; }
    public void setPolicyType(String policyType)      { this.policyType = policyType; }
    public void setEmail(String email)                { this.email = email; }
    public void setPhone(String phone)                { this.phone = phone; }
    public void setIsActive(Boolean isActive)         { this.isActive = isActive; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}