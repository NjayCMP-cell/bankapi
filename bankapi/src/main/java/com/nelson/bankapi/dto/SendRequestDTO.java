package com.nelson.bankapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class SendRequestDTO {

    @NotBlank(message = "Recipient username cannot be empty")
    private String toUsername;

    @Positive(message = "Amount must be greater than zero")
    private double amount;

    public SendRequestDTO() {}

    public String getToUsername() { return toUsername; }
    public double getAmount() { return amount; }
}
