package com.nelson.bankapi.service;

import com.nelson.bankapi.model.BankAccount;
import com.nelson.bankapi.model.Transaction;
import com.nelson.bankapi.repository.BankAccountRepository;
import com.nelson.bankapi.repository.TransactionRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.nelson.bankapi.dto.AccountRequestDTO;
import com.nelson.bankapi.dto.AccountResponseDTO;
import com.nelson.bankapi.dto.TransactionResponseDTO;
import com.nelson.bankapi.exception.AccountNotFoundException;
import com.nelson.bankapi.exception.InsufficientFundsException;
import com.nelson.bankapi.messaging.TransactionProducer;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BankAccountService {

    private final BankAccountRepository repository;
    private final TransactionRepository transactionRepository;
    private final RedisTemplate<String, String> redisTemplate;
    private final TransactionProducer transactionProducer;

    public BankAccountService(BankAccountRepository repository, TransactionRepository transactionRepository,
                               RedisTemplate<String, String> redisTemplate, TransactionProducer transactionProducer) {
        this.repository = repository;
        this.transactionRepository = transactionRepository;
        this.redisTemplate = redisTemplate;
        this.transactionProducer = transactionProducer;
    }

    // returns only accounts belonging to the logged-in user
    public List<AccountResponseDTO> getAccountsForUser(String username) {
        return repository.findByUsername(username).stream()
                .map(account -> AccountResponseDTO.fromEntity(account, getTransactions(account.getId())))
                .collect(Collectors.toList());
    }

    public AccountResponseDTO createAccount(AccountRequestDTO request, String username) {
        BankAccount account = new BankAccount(request.getOwnerName(), request.getInitialBalance(), username);
        repository.save(account);
        return AccountResponseDTO.fromEntity(account, List.of());
    }

    public AccountResponseDTO getAccount(String id) {
        String cacheKey = "account:" + id;
        String cachedBalance = redisTemplate.opsForValue().get(cacheKey);

        BankAccount account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + id));

        // use cached balance if available but always use real ownerName from DB
        double balance = cachedBalance != null ? Double.parseDouble(cachedBalance) : account.getBalance();

        if (cachedBalance == null) {
            redisTemplate.opsForValue().set(cacheKey, String.valueOf(account.getBalance()));
        }

        return new AccountResponseDTO(account.getId(), account.getOwnerName(), balance, getTransactions(id));
    }

    public AccountResponseDTO deposit(String id, double amount) {
        BankAccount account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + id));

        account.deposit(amount);
        repository.save(account);

        transactionRepository.save(new Transaction(id, "DEPOSIT", amount));
        transactionProducer.sendTransaction("DEPOSIT: account " + id + " amount " + amount);
        redisTemplate.opsForValue().getOperations().delete("account:" + id);

        return AccountResponseDTO.fromEntity(account, getTransactions(id));
    }

    public AccountResponseDTO withdraw(String id, double amount) {
        BankAccount account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + id));

        boolean result = account.withdraw(amount);
        if (!result) throw new InsufficientFundsException("Insufficient funds");

        repository.save(account);

        transactionRepository.save(new Transaction(id, "WITHDRAWAL", amount));
        transactionProducer.sendTransaction("WITHDRAW: account " + id + " amount " + amount);
        redisTemplate.opsForValue().getOperations().delete("account:" + id);

        return AccountResponseDTO.fromEntity(account, getTransactions(id));
    }

    // credits balance directly — used by Paystack webhook after payment verified
    public void creditFromPaystack(String accountId, double amount) {
        BankAccount account = repository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + accountId));

        account.deposit(amount);
        repository.save(account);

        transactionRepository.save(new Transaction(accountId, "DEPOSIT", amount));
        transactionProducer.sendTransaction("PAYSTACK_DEPOSIT: account " + accountId + " amount " + amount);
        redisTemplate.opsForValue().getOperations().delete("account:" + accountId);
    }

    private List<TransactionResponseDTO> getTransactions(String accountId) {
        return transactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId)
                .stream()
                .map(TransactionResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
