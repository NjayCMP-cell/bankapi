package com.nelson.bankapi.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    private String id;

    private String accountId;
    private String type; // "DEPOSIT", "WITHDRAWAL", "SEND", "RECEIVE"
    private double amount;
    private String counterparty; // username of the other party for SEND/RECEIVE
    private LocalDateTime createdAt;

    public Transaction() {}

    public Transaction(String accountId, String type, double amount, String counterparty) {
        this.id = UUID.randomUUID().toString();
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.counterparty = counterparty;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getAccountId() { return accountId; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getCounterparty() { return counterparty; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
