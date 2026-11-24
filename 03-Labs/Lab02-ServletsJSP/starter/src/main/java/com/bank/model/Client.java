package com.bank.model;

/* © Copyright 2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. */

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Client entity representing a bank customer.
 * 
 * TODO: Complete this class by implementing:
 * 1. Constructors (default and parameterized)
 * 2. Getters and setters for all fields
 * 3. toString() method for debugging
 */
public class Client {
    
    private Long id;
    private String name;
    private String email;
    private List<Account> accounts = new ArrayList<>() ;
    
    // TODO: Add default constructor
    // Initialize the accounts list to avoid NullPointerException
    // not needed here
    public Client() {
        accounts = new ArrayList<>();
    }
    // TODO: Add constructor with name and email parameters
    // Don't forget to initialize the accounts list
    public Client(String name, String email) {
        name = Objects.requireNonNull(name);
        email = Objects.requireNonNull(email);
    }
    
    // TODO: Add getter for id
    public Long getId() {
        return id;
    }


    // TODO: Add setter for id
    public void setId(Long id) {
        this.id = Objects.requireNonNull(id);
    }


    // TODO: Add getter for name
    public String getName() {
        return name;
    }


    // TODO: Add setter for name
    public void setName(String name) {
        this.name = Objects.requireNonNull(name);
    }

    // TODO: Add getter for email
    public String getEmail() {
        return email;
    }

    // TODO: Add setter for email
    public void setEmail(String email) {

        this.email = Objects.requireNonNull(email);
    }


    // TODO: Add getter for accounts
    public List<Account> getAccounts() {
        return List.copyOf(accounts);
    }

    // TODO: Add setter for accounts
    public void setAccounts(List<Account> accounts) {

        this.accounts = List.copyOf(Objects.requireNonNull(accounts));
    }

      public void addAccount(Account account) {
        accounts.add(Objects.requireNonNull(account));
        account.setClientId(id);
    }

    public void removeAccount(Account account) {
        accounts.remove(Objects.requireNonNull(account));
    }

    // TODO: Add toString() method
    // Include id, name, email, and number of accounts
    @Override
    public String toString() {
        return "Client{" + "id=" + id + ", name='" + name + '\'' + ", email='" + email + '\'' +
                ", accounts=" + accounts.size() + '}';
    }

    @Override
    public boolean equals(Object object){
        return object instanceof Client client &&
                client.id.equals(id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

