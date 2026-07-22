package com.nelson.bankapi.controller;
import com.nelson.bankapi.dto.AccountRequestDTO;
import com.nelson.bankapi.dto.AccountResponseDTO;
import com.nelson.bankapi.service.BankAccountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class BankAccountController {

    private final BankAccountService bankAccountService;

    public BankAccountController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @GetMapping
    public List<AccountResponseDTO> getAllAccounts() {
        return bankAccountService.getAllAccounts();
    }

    @PostMapping
    public AccountResponseDTO createAccount(@Valid @RequestBody AccountRequestDTO request) {
        return bankAccountService.createAccount(request);
    }
    @GetMapping("/{id}")
    public AccountResponseDTO getAccount(@PathVariable String id) {
          return  bankAccountService.getAccount(id);
        
    }
    @PostMapping("/{id}/deposit")
    public AccountResponseDTO deposit(@PathVariable String id, @RequestParam double deposit) {
          return bankAccountService.deposit(id, deposit);
        


    }
    @PostMapping("/{id}/withdraw")
    public AccountResponseDTO withdraw(@PathVariable String id, @RequestParam double withdraw){
         return bankAccountService.withdraw(id, withdraw);
        

    }
    @GetMapping("/{id}/balance")
    public double getBalance(@PathVariable String id) {
         return  bankAccountService.getAccount(id).getBalance();
        

    }
    




   
    

    // Inner classes for request bodies
}  