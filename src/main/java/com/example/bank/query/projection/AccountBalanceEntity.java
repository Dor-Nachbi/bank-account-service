package com.example.bank.query.projection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AccountBalanceEntity {

    @Id
    private String accountId;

    private int balance;

    protected AccountBalanceEntity() {
    }

    public AccountBalanceEntity(String accountId, int balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
