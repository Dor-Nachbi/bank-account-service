package com.example.bank.command.aggregate;

import com.example.bank.command.api.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class BankAccountAggregate {

    @AggregateIdentifier
    private String accountId;

    private int balance;

    protected BankAccountAggregate() {
    }

    // Open account
    @CommandHandler
    public BankAccountAggregate(OpenAccountCommand command) {
        apply(new AccountOpenedEvent(command.getAccountId()));
    }

    // Deposit
    @CommandHandler
    public void handle(DepositMoneyCommand command) {
        if (command.getAmount() <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        apply(new MoneyDepositedEvent(accountId, command.getAmount()));
    }

    // Withdraw
    @CommandHandler
    public void handle(WithdrawMoneyCommand command) {
        if (command.getAmount() <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (balance - command.getAmount() < 0) {
            throw new IllegalStateException("Insufficient balance");
        }
        apply(new MoneyWithdrawnEvent(accountId, command.getAmount()));
    }

    // Event handlers

    @EventSourcingHandler
    public void on(AccountOpenedEvent event) {
        this.accountId = event.getAccountId();
        this.balance = 0;
    }

    @EventSourcingHandler
    public void on(MoneyDepositedEvent event) {
        this.balance += event.getAmount();
    }

    @EventSourcingHandler
    public void on(MoneyWithdrawnEvent event) {
        this.balance -= event.getAmount();
    }
}
