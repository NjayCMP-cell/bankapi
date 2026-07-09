package com.nelson.bankapi.model;

import jakarta.persistence.*;

// TODO: mark this class as a JPA entity (maps to a database table)
@Entity
@Table(name = "users")
public class User {

    // TODO: mark this field as the primary key
    @Id
    // TODO: tell JPA to auto-generate the ID using UUID strategy
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    // TODO: this column must be unique and cannot be null
    @Column(unique = true, nullable = false)
    private String username;

    // TODO: this column cannot be null
    @Column(nullable = false)
    private String password;

    // TODO: no-arg constructor
    public User() {}

    // TODO: full constructor — takes username and password
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // TODO: getters for id, username and password
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    // TODO: setter for password only (id and username should never change)
    public void setPassword(String password) { this.password = password; }
}
