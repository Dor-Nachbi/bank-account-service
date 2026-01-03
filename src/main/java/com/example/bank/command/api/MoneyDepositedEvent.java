package com.example.bank.command.api;

public class MoneyDepositedEvent {

    private String accountId;
    private int amount;

    protected MoneyDepositedEvent() {
    }

    public MoneyDepositedEvent(String accountId, int amount) {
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
