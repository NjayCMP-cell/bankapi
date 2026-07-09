package com.nelson.bankapi.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

// TODO: mark this class as a Spring component so it can be injected anywhere
@Component
public class JwtUtil {

    // TODO: inject the jwt.secret value from application.properties
    @Value("${jwt.secret}")
    private String secret;

    // TODO: inject the jwt.expiration value from application.properties
    @Value("${jwt.expiration}")
    private long expiration;

    // TODO: converts the secret string into a cryptographic signing key
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // TODO: generates a JWT token for a given username
    // uses the signing key, sets the subject (username), issued date, and expiration date
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) 
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration ))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // TODO: extracts the username from a token
    // parses the token using the signing key and gets the subject
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
