package com.bank.model;

import java.io.Serializable;
import java.util.Objects;

// Java Bean
public class Client implements Serializable{
    private static final long serialVersionUID = 1L;
    private Long id;
    private String name;
    private String email;
    private String phone;

    public Client(){}
    public Client(Long id, String name, String email, String phone){
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.email = Objects.requireNonNull(email);
        this.phone = Objects.requireNonNull(phone);
    }

    // Getters
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }
    // Setters
    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPhone(String phone) {
        this.phone = phone;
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

    @Override
    public String toString(){
        return "Client{id ="+ id +", name =" + name +",email ="+ email +", phone=" + phone;
    }




}