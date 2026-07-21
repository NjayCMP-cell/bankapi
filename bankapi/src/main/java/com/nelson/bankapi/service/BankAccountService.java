package com.nelson.bankapi.service;

import com.nelson.bankapi.model.BankAccount;
import com.nelson.bankapi.repository.BankAccountRepository;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.nelson.bankapi.dto.AccountRequestDTO;
import com.nelson.bankapi.dto.AccountResponseDTO;
import com.nelson.bankapi.exception.AccountNotFoundException;
import com.nelson.bankapi.exception.InsufficientFundsException;
@Service
public class BankAccountService {

    private final BankAccountRepository repository;
    private final RedisTemplate<String, String> redisTemplate;

    public BankAccountService(BankAccountRepository repository, RedisTemplate<String, String> redisTemplate) {
        this.repository = repository;
        this.redisTemplate = redisTemplate;
    }

    public AccountResponseDTO createAccount(AccountRequestDTO request) {
        BankAccount account = new BankAccount(request.getOwnerName(), request.getInitialBalance());
        repository.save(account);
        return AccountResponseDTO.fromEntity(account);
    }

    public AccountResponseDTO getAccount(String id) {
        String cacheKey = "account:" + id;
        String cachedBalance = redisTemplate.opsForValue().get(cacheKey);
        if (cachedBalance != null) {
            return new AccountResponseDTO(id, "cached", Double.parseDouble(cachedBalance));

        }
        BankAccount account = repository.findById(id).orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + id));
        redisTemplate.opsForValue().set(cacheKey, String.valueOf(account.getBalance()));
        return AccountResponseDTO.fromEntity(account);
    }

    public AccountResponseDTO deposit(String id, double amount) {
        BankAccount account = repository.findById(id).orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + id));
        
        account.deposit(amount);
    
        repository.save(account);
        redisTemplate.opsForValue().getOperations().delete("account:" + id);

        return AccountResponseDTO.fromEntity(account);
    }

    public AccountResponseDTO withdraw(String id, double amount) {
        BankAccount account = repository.findById(id).orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + id));
        
        boolean result = account.withdraw(amount);
        if (!result) throw new InsufficientFundsException("Insufficient funds");
         repository.save(account);

         redisTemplate.opsForValue().getOperations().delete("account:" + id);


        return AccountResponseDTO.fromEntity(account);
    }
}
