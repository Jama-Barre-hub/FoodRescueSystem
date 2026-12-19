package com.mycompany.testfx;

/*
 * Project: Food Rescue System (BICS 1304 Practical Demo 2, Group 5)
 * Author: Jama Barre Adan
 * Matric Number: 2516191
 */

import java.util.Objects;

/**
 * Stores the common account details shared by Donor and Recipient.
 */
public class User {

    private final String userId;
    private String name;
    private String email;

    public User(String userId, String name, String email) {
        this.userId = Objects.requireNonNull(userId, "User ID is required");
        this.name = Objects.requireNonNull(name, "Name is required");
        this.email = Objects.requireNonNull(email, "Email is required");
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "Name is required");
    }

    public void setEmail(String email) {
        this.email = Objects.requireNonNull(email, "Email is required");
    }
}
