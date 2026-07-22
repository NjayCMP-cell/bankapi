package com.nelson.bankapi.service;

import com.nelson.bankapi.dto.AuthRequestDTO;
import com.nelson.bankapi.dto.AuthResponseDTO;
import com.nelson.bankapi.dto.RegisterRequestDTO;
import com.nelson.bankapi.model.BankAccount;
import com.nelson.bankapi.model.User;
import com.nelson.bankapi.repository.BankAccountRepository;
import com.nelson.bankapi.repository.UserRepository;
import com.nelson.bankapi.security.JwtUtil;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BankAccountRepository bankAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, BankAccountRepository bankAccountRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.bankAccountRepository = bankAccountRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String register(RegisterRequestDTO request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already taken");
        }
        User user = new User(
            request.getUsername(),
            passwordEncoder.encode(request.getPassword()),
            request.getFirstName(),
            request.getSurname(),
            request.getDateOfBirth()
        );
        userRepository.save(user);

        // link the account to the username so we can filter by owner later
        String ownerName = request.getFirstName() + " " + request.getSurname();
        BankAccount account = new BankAccount(ownerName, 0.0, request.getUsername());
        bankAccountRepository.save(account);

        return "User registered successfully";
    }

    public AuthResponseDTO login(AuthRequestDTO request) {
        Optional<User> optionalUser = userRepository.findByUsername(request.getUsername());
        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found");
        }
        User user = optionalUser.get();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        String token = jwtUtil.generateToken(user.getUsername());
        return new AuthResponseDTO(token, user.getUsername());
    }
}
