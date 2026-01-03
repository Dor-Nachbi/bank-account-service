package com.example.bank.query.projection;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountBalanceRepository
        extends JpaRepository<AccountBalanceEntity, String> {
}
