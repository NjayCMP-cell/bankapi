package com.nelson.bankapi.dto;

import com.nelson.bankapi.model.BankAccount;
import java.util.List;

public class AccountResponseDTO {

    private String id;
    private String ownerName;
    private double balance;
    private List<TransactionResponseDTO> transactions;

    public AccountResponseDTO(String id, String ownerName, double balance, List<TransactionResponseDTO> transactions) {
        this.id = id;
        this.ownerName = ownerName;
        this.balance = balance;
        this.transactions = transactions;
    }

    public String getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public List<TransactionResponseDTO> getTransactions() { return transactions; }

    public static AccountResponseDTO fromEntity(BankAccount account, List<TransactionResponseDTO> transactions) {
        return new AccountResponseDTO(account.getId(), account.getOwnerName(), account.getBalance(), transactions);
    }
}
