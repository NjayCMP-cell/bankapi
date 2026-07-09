package com.nelson.bankapi.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class AccountRequestDTO {
    @NotBlank(message = "Owner name cannot be empty")
    private String  ownerName;
    @PositiveOrZero(message = "Initial balance cannot be negative")
    private double initialBalance;

    public AccountRequestDTO(){};
    public AccountRequestDTO(String ownerName, double initialBalance){

        this.ownerName = ownerName;
        this.initialBalance = initialBalance;

    }

    public String getOwnerName(){
        return ownerName;
    }

    public double getInitialBalance(){
        return  initialBalance;
    }


}