package com.example.bank.command.api;

public class AccountOpenedEvent {

    private String accountId;

    protected AccountOpenedEvent() {
    }

    public AccountOpenedEvent(String accountId) {
        this.accountId = accountId;
    }

    public String getAccountId() {
        return accountId;
    }
}
