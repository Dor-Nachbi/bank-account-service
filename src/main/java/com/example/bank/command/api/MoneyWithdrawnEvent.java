package com.example.bank.command.api;

public class MoneyWithdrawnEvent {

    private String accountId;
    private int amount;

    protected MoneyWithdrawnEvent() {
    }

    public MoneyWithdrawnEvent(String accountId, int amount) {
        this.accountId = accountId;
        this.amount = amount;
    }

    public String getAccountId() {
        return accountId;
    }

    public int getAmount() {
        return amount;
    }
}
