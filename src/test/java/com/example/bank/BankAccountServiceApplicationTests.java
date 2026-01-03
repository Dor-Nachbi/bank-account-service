package com.example.bank;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BankAccountServiceApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    /**
     * Verifies that the Spring context loads successfully.
     */
    @Test
    void contextLoads() {
        // context load verification
    }

    /**
     * End-to-end test:
     * Open account and verify initial balance via Query API.
     */
    @Test
    void openAccount_createsAccountWithZeroBalance() throws Exception {
        String accountId = mockMvc.perform(post("/accounts"))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        // wait for projection (eventual consistency)
        Thread.sleep(300);

        mockMvc.perform(get("/accounts/{id}/balance", accountId))
                .andExpect(status().isOk())
                .andExpect(content().string("0"));
    }

    /**
     * Deposit money and verify balance via Query API.
     */
    @Test
    void depositMoney_updatesBalance() throws Exception {
        String accountId = mockMvc.perform(post("/accounts"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        mockMvc.perform(
                post("/accounts/{id}/deposit?amount=100", accountId)
        ).andExpect(status().isOk());

        Thread.sleep(300);

        mockMvc.perform(get("/accounts/{id}/balance", accountId))
                .andExpect(status().isOk())
                .andExpect(content().string("100"));
    }

    /**
     * Withdraw money and verify updated balance.
     */
    @Test
    void withdrawMoney_updatesBalance() throws Exception {
        String accountId = mockMvc.perform(post("/accounts"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        mockMvc.perform(
                post("/accounts/{id}/deposit?amount=200", accountId)
        ).andExpect(status().isOk());

        mockMvc.perform(
                post("/accounts/{id}/withdraw?amount=50", accountId)
        ).andExpect(status().isOk());

        Thread.sleep(300);

        mockMvc.perform(get("/accounts/{id}/balance", accountId))
                .andExpect(status().isOk())
                .andExpect(content().string("150"));
    }

    /**
     * Negative test:
     * Withdrawal should fail when balance is insufficient.
     */
    @Test
    void withdrawFails_whenBalanceIsInsufficient() throws Exception {
        String accountId = mockMvc.perform(post("/accounts"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        mockMvc.perform(
                        post("/accounts/{id}/withdraw?amount=50", accountId)
                )
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Insufficient balance"));
    }
}
