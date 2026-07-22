package com.nelson.bankapi.controller;

import com.nelson.bankapi.service.BankAccountService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.Map;

@RestController
@RequestMapping("/paystack")
public class PaystackController {

    private final BankAccountService bankAccountService;

    @Value("${paystack.secret.key}")
    private String paystackSecretKey;

    public PaystackController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @PostMapping("/webhook")
    public ResponseEntity<String> handleWebhook(
            @RequestHeader("x-paystack-signature") String signature,
            @RequestBody String rawBody) {

        // Step 1: verify the request actually came from Paystack
        if (!isValidSignature(rawBody, signature)) {
            return ResponseEntity.status(401).body("Invalid signature");
        }

        // Step 2: parse the event — we only care about charge.success
        // rawBody is a JSON string — we do a simple string check to avoid extra dependencies
        if (!rawBody.contains("\"event\":\"charge.success\"")) {
            return ResponseEntity.ok("Event ignored");
        }

        // Step 3: extract accountId and amount from metadata
        // Paystack sends metadata we attach when initiating the charge from Flutter
        try {
            String accountId = extractField(rawBody, "account_id");
            String amountStr = extractField(rawBody, "amount"); // amount in kobo
            double amountNaira = Double.parseDouble(amountStr) / 100.0;

            bankAccountService.creditFromPaystack(accountId, amountNaira);
            return ResponseEntity.ok("Balance credited");
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Failed to process webhook: " + e.getMessage());
        }
    }

    // HMAC-SHA512 signature verification — same algorithm Paystack uses
    private boolean isValidSignature(String body, String signature) {
        try {
            Mac mac = Mac.getInstance("HmacSHA512");
            mac.init(new SecretKeySpec(paystackSecretKey.getBytes(), "HmacSHA512"));
            byte[] hash = mac.doFinal(body.getBytes());
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) hex.append(String.format("%02x", b));
            return hex.toString().equals(signature);
        } catch (Exception e) {
            return false;
        }
    }

    // simple field extractor from JSON string — avoids needing Jackson manually here
    private String extractField(String json, String field) {
        String key = "\"" + field + "\":\"";
        int start = json.indexOf(key);
        if (start == -1) {
            // try numeric field (no quotes around value)
            key = "\"" + field + "\":";
            start = json.indexOf(key);
            if (start == -1) throw new RuntimeException("Field not found: " + field);
            start += key.length();
            int end = json.indexOf(",", start);
            if (end == -1) end = json.indexOf("}", start);
            return json.substring(start, end).trim();
        }
        start += key.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
}
