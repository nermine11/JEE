package com.bank.model;

/* © Copyright 2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. */

import java.util.Objects;

/**
 * Account entity representing a bank account.
 * 
 * TODO: Complete this class by implementing:
 * 1. Constructors (default and parameterized)
 * 2. Getters and setters for all fields
 * 3. toString() method for debugging
 */
public class Account {
    
    private Long id;
    private String number;
    private double balance;
    private String type; // CHECKING or SAVINGS
    private Long clientId;
    
    // TODO: Add default constructor

    public Account() {
    }
    
    // TODO: Add constructor with all parameters
    // Parameters: number, balance, type, clientId
    public Account(String number, double balance, String type, Long clientId) {
        this.number = Objects.requireNonNull(number);
        this.balance = balance;
        this.type = Objects.requireNonNull(type);
        this.clientId = Objects.requireNonNull(clientId);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
    
    // TODO: Add toString() method
    // Include id, number, balance, type, and clientId
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", number='" + number + '\'' +
                ", balance=" + balance +
                ", type='" + type + '\'' +
                ", clientId=" + clientId +
                '}';
    }

    @Override
    public boolean equals(Object object){
        return object instanceof Account account &&
                account.id.equals(id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


}

// Made with Bob
