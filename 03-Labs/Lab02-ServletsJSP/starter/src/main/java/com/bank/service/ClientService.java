package com.bank.service;


import com.bank.model.Client;
import com.bank.model.Account;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

/**
 * Service class for managing clients.
 * Uses in-memory storage (will be replaced with database in Lab 3).
 * 
 * TODO: Implement all CRUD operations:
 * 1. findAll() - retrieve all clients
 * 2. findById(Long id) - find client by ID
 * 3. create(Client client) - add new client
 * 4. update(Client client) - update existing client
 * 5. delete(Long id) - remove client
 * 6. findByName(String name) - search clients by name
 */
public class ClientService {
    
    // In-memory storage
    private final Map<Long, Client> clients = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1L);
    
    /**
     * Retrieve all clients.
     * 
     * TODO: Implement this method
     * Hint: Use clients.values() and convert to List
     * 
     * @return List of all clients
     */
    public List<Client> findAll() {
        return clients.values().stream().toList();
    }
    
    /**
     * Find a client by ID.
     * 
     * TODO: Implement this method
     * Hint: Use clients.get(id)
     * 
     * @param id The client ID
     * @return The client if found, null otherwise
     */
    public Client findById(Long id) {
        Objects.requireNonNull(id);
        return clients.getOrDefault(id, null);
    }
    
    /**
     * Create a new client.
     * TODO: Implement this method
     * Steps:
     * 1. Generate new ID using nextId++
     * 2. Set the ID on the client
     * 3. Add client to the map
     * 4. Return the created client
     * 
     * @param client The client to create
     * @return The created client with ID set
     */
    public Client create(Client client) {
        Objects.requireNonNull(client);
        // TODO: Generate ID and save client
        Long id = nextId.getAndIncrement();
        client.setId(id);
        clients.put(id, client);
        return client;
    }
    
    /**
     * Update an existing client.
     * 
     * TODO: Implement this method
     * Steps:
     * 1. Check if client exists
     * 2. Update the client in the map
     * 3. Return the updated client
     * 
     * @param client The client to update
     * @return The updated client, or null if not found
     */
    public Client update(Client client) {
        // TODO: Update client if exists
        Objects.requireNonNull(client);
        if(clients.containsValue(client)){
            clients.put(client.getId(), client);
        }
        return client;
    }
    
    /**
     * Delete a client by ID.
     * 
     * TODO: Implement this method
     * Hint: Use clients.remove(id)
     * 
     * @param id The client ID to delete
     * @return true if deleted, false if not found
     */
    public boolean delete(Long id) {
        // TODO: Remove client from map
        Objects.requireNonNull(id);
        return clients.remove(id) != null;
    }
    
    /**
     * Search clients by name (partial match, case-insensitive).
     * 
     * TODO: Implement this method
     * Hint: Use stream() and filter() with contains()
     * 
     * @param name The name to search for
     * @return List of matching clients
     */
    public List<Client> findByName(String name) {
        // TODO: Filter clients by name
        Objects.requireNonNull(name);
        return clients.values().stream()
                .filter(client -> client.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
    
    /**
     * Add an account to a client.
     * 
     * TODO: Implement this method (optional)
     * 
     * @param clientId The client ID
     * @param account The account to add
     * @return true if added, false if client not found
     */
    public boolean addAccount(Long clientId, Account account) {
        // TODO: Add account to client's account list
        var client = clients.getOrDefault(clientId, null);
        if (client == null) {
            return false;
        }else {
            client.addAccount(account);
            return true;
        }
    }
    
    /**
     * Get the total number of clients.
     * 
     * @return The number of clients
     */
    public int count() {
        return clients.size();
    }

    /**
     * Initialize with sample data.
     * from soluttion
     */
    public void initializeSampleData() {
        // Create sample clients
        Client client1 = new Client("Jean Dupont", "jean.dupont@example.com");
        create(client1);

        // Add accounts to client1
        Account account1 = new Account("FR7612345678901234567890123", 1500.00, "CHECKING", client1.getId());
        account1.setId(1L);
        client1.addAccount(account1);

        Account account2 = new Account("FR7698765432109876543210987", 5000.00, "SAVINGS", client1.getId());
        account2.setId(2L);
        client1.addAccount(account2);

        Client client2 = new Client("Marie Martin", "marie.martin@example.com");
        create(client2);

        // Add account to client2
        Account account3 = new Account("FR7611111111111111111111111", 2500.00, "CHECKING", client2.getId());
        account3.setId(3L);
        client2.addAccount(account3);

        Client client3 = new Client("Pierre Durand", "pierre.durand@example.com");
        create(client3);

        // Add accounts to client3
        Account account4 = new Account("FR7622222222222222222222222", 3000.00, "CHECKING", client3.getId());
        account4.setId(4L);
        client3.addAccount(account4);

        Account account5 = new Account("FR7633333333333333333333333", 10000.00, "SAVINGS", client3.getId());
        account5.setId(5L);
        client3.addAccount(account5);

        Client client4 = new Client("Sophie Bernard", "sophie.bernard@example.com");
        create(client4);

        Client client5 = new Client("Luc Petit", "luc.petit@example.com");
        create(client5);

        // Add account to client5
        Account account6 = new Account("FR7644444444444444444444444", 750.00, "CHECKING", client5.getId());
        account6.setId(6L);
        client5.addAccount(account6);
    }

}

