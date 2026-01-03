package com.example.bank.kafka;

import com.example.bank.command.api.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class BankAccountEventPublisher {

    private static final String TOPIC = "bank-account-events";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public BankAccountEventPublisher(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @EventHandler
    public void on(AccountOpenedEvent event) {
        publish(event);
    }

    @EventHandler
    public void on(MoneyDepositedEvent event) {
        publish(event);
    }

    @EventHandler
    public void on(MoneyWithdrawnEvent event) {
        publish(event);
    }

    private void publish(Object event) {
        try {
            String json = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(TOPIC, json);
        } catch (Exception e) {
            throw new RuntimeException("Failed to publish event to Kafka", e);
        }
    }
}
