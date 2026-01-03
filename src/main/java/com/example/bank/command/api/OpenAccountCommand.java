package com.example.bank.command.api;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class OpenAccountCommand {

    @TargetAggregateIdentifier
    private final String accountId;

    public OpenAccountCommand(String accountId) {
        this.accountId = accountId;
    }

    public String getAccountId() {
        return accountId;
    }
}
