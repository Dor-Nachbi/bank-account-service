package com.example.bank.command.api;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountCommandController {

    private final CommandGateway commandGateway;

    public AccountCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public ResponseEntity<String> openAccount() {
        String accountId = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new OpenAccountCommand(accountId));
        return ResponseEntity.status(HttpStatus.CREATED).body(accountId);
    }

    @PostMapping("/{accountId}/deposit")
    public ResponseEntity<String> deposit(
            @PathVariable String accountId,
            @RequestParam int amount) {

        commandGateway.sendAndWait(
                new DepositMoneyCommand(accountId, amount)
        );

        return ResponseEntity.ok("Deposit successful");
    }

    @PostMapping("/{accountId}/withdraw")
    public ResponseEntity<String> withdraw(
            @PathVariable String accountId,
            @RequestParam int amount) {

        commandGateway.sendAndWait(
                new WithdrawMoneyCommand(accountId, amount)
        );

        return ResponseEntity.ok("Withdraw successful");
    }
}
