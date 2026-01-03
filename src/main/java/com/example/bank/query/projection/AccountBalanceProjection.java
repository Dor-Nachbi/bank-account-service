package com.example.bank.query.projection;

import com.example.bank.command.api.*;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class AccountBalanceProjection {

    private final AccountBalanceRepository repository;

    public AccountBalanceProjection(AccountBalanceRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(AccountOpenedEvent event) {
        repository.save(new AccountBalanceEntity(event.getAccountId(), 0));
    }

    @EventHandler
    public void on(MoneyDepositedEvent event) {
        AccountBalanceEntity entity =
                repository.findById(event.getAccountId()).orElseThrow();

        entity.setBalance(entity.getBalance() + event.getAmount());
        repository.save(entity);
    }

    @EventHandler
    public void on(MoneyWithdrawnEvent event) {
        AccountBalanceEntity entity =
                repository.findById(event.getAccountId()).orElseThrow();

        entity.setBalance(entity.getBalance() - event.getAmount());
        repository.save(entity);
    }
}
