package com.nelson.bankapi.dto;
import com.nelson.bankapi.model.BankAccount;



public class AccountResponseDTO {
    String id;
    String ownerName;
    double balance;

    public AccountResponseDTO(String id, String ownerName, double balance) {

        this.id = id;
        this.ownerName = ownerName;
        this.balance = balance;

    }
    public String getId() {
            return id;
    }
     public String getOwnerName() {
            return ownerName;
    }

    public double getBalance(){
            return balance;
    }

    public static AccountResponseDTO fromEntity(BankAccount account) {
       return new AccountResponseDTO(account.getId(), account.getOwnerName(), account.getBalance());

    }

}