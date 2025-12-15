package com.SEG3502.UYP_PMS.domain.userManagement.entities;

public abstract class User {
    protected String username;
    protected String firstname;
    protected String lastname;
    protected String email;
    protected String password;

    User(
        String username,
        String firstname,
        String lastname,
        String email,
        String password
    ) {
        this.username = username;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.password = password;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
