package com.example.bank.command.aggregate;

import com.example.bank.command.api.*;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BankAccountAggregateTest {

    private AggregateTestFixture<BankAccountAggregate> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(BankAccountAggregate.class);
    }

    @Test
    void shouldOpenAccount() {
        fixture
                .givenNoPriorActivity()
                .when(new OpenAccountCommand("acc-1"))
                .expectEvents(new AccountOpenedEvent("acc-1"));
    }

    @Test
    void shouldDepositMoney() {
        fixture
                .given(new AccountOpenedEvent("acc-1"))
                .when(new DepositMoneyCommand("acc-1", 100))
                .expectEvents(new MoneyDepositedEvent("acc-1", 100));
    }

    @Test
    void shouldWithdrawMoney() {
        fixture
                .given(
                        new AccountOpenedEvent("acc-1"),
                        new MoneyDepositedEvent("acc-1", 200)
                )
                .when(new WithdrawMoneyCommand("acc-1", 150))
                .expectEvents(new MoneyWithdrawnEvent("acc-1", 150));
    }

    @Test
    void shouldRejectWithdrawWhenInsufficientBalance() {
        fixture
                .given(
                        new AccountOpenedEvent("acc-1"),
                        new MoneyDepositedEvent("acc-1", 100)
                )
                .when(new WithdrawMoneyCommand("acc-1", 150))
                .expectException(IllegalStateException.class);
    }

    @Test
    void shouldRejectNegativeDeposit() {
        fixture
                .given(new AccountOpenedEvent("acc-1"))
                .when(new DepositMoneyCommand("acc-1", -10))
                .expectException(IllegalArgumentException.class);
    }
}
