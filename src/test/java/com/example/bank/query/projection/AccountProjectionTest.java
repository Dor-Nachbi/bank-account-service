package com.example.bank.query.projection;

import com.example.bank.command.api.*;
import com.example.bank.query.projection.AccountBalanceEntity;
import com.example.bank.query.projection.AccountBalanceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AccountProjectionTest {

    private AccountBalanceRepository repository;
    private AccountBalanceProjection projection;

    @BeforeEach
    void setUp() {
        repository = mock(AccountBalanceRepository.class);
        projection = new AccountBalanceProjection(repository);
    }

    @Test
    void accountOpened_createsAccountWithZeroBalance() {
        String accountId = "acc-1";

        projection.on(new AccountOpenedEvent(accountId));

        ArgumentCaptor<AccountBalanceEntity> captor =
                ArgumentCaptor.forClass(AccountBalanceEntity.class);

        verify(repository).save(captor.capture());

        AccountBalanceEntity saved = captor.getValue();
        assertThat(saved.getAccountId()).isEqualTo(accountId);
        assertThat(saved.getBalance()).isEqualTo(0);
    }

    @Test
    void moneyDeposited_updatesBalance() {
        String accountId = "acc-2";

        AccountBalanceEntity existing =
                new AccountBalanceEntity(accountId, 50);

        when(repository.findById(accountId))
                .thenReturn(java.util.Optional.of(existing));

        projection.on(new MoneyDepositedEvent(accountId, 100));

        ArgumentCaptor<AccountBalanceEntity> captor =
                ArgumentCaptor.forClass(AccountBalanceEntity.class);

        verify(repository).save(captor.capture());

        assertThat(captor.getValue().getBalance()).isEqualTo(150);
    }

    @Test
    void moneyWithdrawn_updatesBalance() {
        String accountId = "acc-3";

        AccountBalanceEntity existing =
                new AccountBalanceEntity(accountId, 200);

        when(repository.findById(accountId))
                .thenReturn(java.util.Optional.of(existing));

        projection.on(new MoneyWithdrawnEvent(accountId, 50));

        ArgumentCaptor<AccountBalanceEntity> captor =
                ArgumentCaptor.forClass(AccountBalanceEntity.class);

        verify(repository).save(captor.capture());

        assertThat(captor.getValue().getBalance()).isEqualTo(150);
    }
}
