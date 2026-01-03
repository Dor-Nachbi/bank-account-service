# Bank Account Service

## Overview

This project implements a **Bank Account Service** using **CQRS (Command Query Responsibility Segregation)**
and **Event Sourcing** with **Axon Framework** and **Spring Boot**.
Domain events are persisted using Axon’s event store and **published to Kafka**
to allow external systems to consume them asynchronously.

The system cleanly separates:
- **Command side** (write operations)
- **Query side** (read operations)
- **Event distribution** (Kafka)

---

## Architecture

### High-Level Flow

```
REST API
   ↓
Command
   ↓
Aggregate
   ↓
Domain Event
   ↓
Event Store (Axon)
   ↓
├── Projection (Query Side) → Query API
└── Kafka (Event Distribution) → External Consumers
```
---

## Technology Stack

- Java 17
- Spring Boot
- Axon Framework
- Apache Kafka
- Spring Kafka
- H2 Database
- Docker & Docker Compose
- Maven

---

## Kafka Integration

Kafka is used as an **event distribution layer**.

- Domain events are first persisted in Axon’s event store.
- A dedicated Axon `@EventHandler` publishes these events to Kafka.
- Kafka enables external consumers to react to domain events without coupling to the command side.

Kafka is **not required** for query operations and does **not** affect system consistency.

---

## Running the Application

### Start Infrastructure (Kafka + Zookeeper)

```bash
docker-compose up -d
```

### Stop Infrastructure

```bash
docker-compose down
```

### Run the Application

```bash
mvn spring-boot:run
```

---

## Kafka Verification

### Enter the Kafka Container

```bash
docker exec -it kafka bash
```

### List Topics

```bash
kafka-topics --bootstrap-server localhost:9092 --list
```

### Consume Messages

```bash
kafka-console-consumer   --bootstrap-server localhost:9092   --topic bank-account-events   --from-beginning
```
---

## REST API

### Open Account

```http
POST /accounts
```

### Deposit Money

```http
POST /accounts/{accountId}/deposit?amount=100
```

### Withdraw Money

```http
POST /accounts/{accountId}/withdraw?amount=50
```

### Get Account Balance

```http
GET /accounts/{accountId}/balance
```