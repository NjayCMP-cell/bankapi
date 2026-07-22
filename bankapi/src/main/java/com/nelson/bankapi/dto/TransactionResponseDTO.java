package com.nelson.bankapi.dto;

import com.nelson.bankapi.model.Transaction;

public class TransactionResponseDTO {

    private String type;
    private double amount;
    private String counterparty;
    private String createdAt;

    public TransactionResponseDTO(String type, double amount, String counterparty, String createdAt) {
        this.type = type;
        this.amount = amount;
        this.counterparty = counterparty;
        this.createdAt = createdAt;
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getCounterparty() { return counterparty; }
    public String getCreatedAt() { return createdAt; }

    public static TransactionResponseDTO fromEntity(Transaction tx) {
        return new TransactionResponseDTO(tx.getType(), tx.getAmount(), tx.getCounterparty(), tx.getCreatedAt().toString());
    }
}
