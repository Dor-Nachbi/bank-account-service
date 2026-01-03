package com.example.bank.query.api;

import com.example.bank.query.projection.AccountBalanceEntity;
import com.example.bank.query.projection.AccountBalanceRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountQueryController {

    private final AccountBalanceRepository repository;

    public AccountQueryController(AccountBalanceRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{accountId}/balance")
    public int getBalance(@PathVariable String accountId) {
        AccountBalanceEntity entity =
                repository.findById(accountId).orElseThrow();

        return entity.getBalance();
    }
}
