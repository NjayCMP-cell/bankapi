package com.nelson.bankapi.controller;

import com.nelson.bankapi.dto.AccountRequestDTO;
import com.nelson.bankapi.dto.AccountResponseDTO;
import com.nelson.bankapi.dto.SendRequestDTO;
import com.nelson.bankapi.service.BankAccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class BankAccountController {

    private final BankAccountService bankAccountService;

    public BankAccountController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    // returns only the logged-in user's accounts — not everyone's
    @GetMapping
    public List<AccountResponseDTO> getMyAccounts() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return bankAccountService.getAccountsForUser(username);
    }

    @PostMapping
    public AccountResponseDTO createAccount(@Valid @RequestBody AccountRequestDTO request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return bankAccountService.createAccount(request, username);
    }

    @GetMapping("/{id}")
    public AccountResponseDTO getAccount(@PathVariable String id) {
        return bankAccountService.getAccount(id);
    }

    @PostMapping("/{id}/deposit")
    public AccountResponseDTO deposit(@PathVariable String id, @RequestParam double amount) {
        return bankAccountService.deposit(id, amount);
    }

    @PostMapping("/{id}/withdraw")
    public AccountResponseDTO withdraw(@PathVariable String id, @RequestParam double amount) {
        return bankAccountService.withdraw(id, amount);
    }

    @GetMapping("/{id}/balance")
    public double getBalance(@PathVariable String id) {
        return bankAccountService.getAccount(id).getBalance();
    }

    @PostMapping("/send")
    public ResponseEntity<String> send(@Valid @RequestBody SendRequestDTO request) {
        String senderUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if (senderUsername.equals(request.getToUsername())) {
            return ResponseEntity.badRequest().body("You cannot send money to yourself");
        }
        bankAccountService.send(senderUsername, request.getToUsername(), request.getAmount());
        return ResponseEntity.ok("Sent ₦" + request.getAmount() + " to @" + request.getToUsername());
    }
}
