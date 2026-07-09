package com.nelson.bankapi.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class AuthRequestDTO {
    @NotBlank(message = "Username cannot be empty")
    private String username;
    @NotBlank(message = "Password cannot be empty")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    public AuthRequestDTO(){}

    public AuthRequestDTO(String username, String password){
        this.username = username;
        this.password = password;
    }

    public String getUsername(){
        return username;

    }
    public String getPassword(){
        return password;
    }
}