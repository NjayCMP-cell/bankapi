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

        transactionRepository.save(new Transaction(id, "DEPOSIT", amount, null));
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

        transactionRepository.save(new Transaction(id, "WITHDRAWAL", amount, null));
        transactionProducer.sendTransaction("WITHDRAW: account " + id + " amount " + amount);
        redisTemplate.opsForValue().getOperations().delete("account:" + id);

        return AccountResponseDTO.fromEntity(account, getTransactions(id));
    }

    public void creditFromPaystack(String accountId, double amount) {
        BankAccount account = repository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + accountId));

        account.deposit(amount);
        repository.save(account);

        transactionRepository.save(new Transaction(accountId, "DEPOSIT", amount, "Paystack"));
        transactionProducer.sendTransaction("PAYSTACK_DEPOSIT: account " + accountId + " amount " + amount);
        redisTemplate.opsForValue().getOperations().delete("account:" + accountId);
    }

    public void send(String senderUsername, String toUsername, double amount) {
        List<BankAccount> senderAccounts = repository.findByUsername(senderUsername);
        if (senderAccounts.isEmpty()) throw new AccountNotFoundException("Sender account not found");
        BankAccount sender = senderAccounts.get(0);

        List<BankAccount> recipientAccounts = repository.findByUsername(toUsername);
        if (recipientAccounts.isEmpty()) throw new RuntimeException("User @" + toUsername + " not found");
        BankAccount recipient = recipientAccounts.get(0);

        if (!sender.withdraw(amount)) throw new InsufficientFundsException("Insufficient funds");
        recipient.deposit(amount);

        repository.save(sender);
        repository.save(recipient);

        transactionRepository.save(new Transaction(sender.getId(), "SEND", amount, toUsername));
        transactionRepository.save(new Transaction(recipient.getId(), "RECEIVE", amount, senderUsername));
        transactionProducer.sendTransaction("SEND: from " + senderUsername + " to " + toUsername + " amount " + amount);
        redisTemplate.opsForValue().getOperations().delete("account:" + sender.getId());
        redisTemplate.opsForValue().getOperations().delete("account:" + recipient.getId());
    }

    private List<TransactionResponseDTO> getTransactions(String accountId) {
        return transactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId)
                .stream()
                .map(TransactionResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
