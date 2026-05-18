package com.example.auth.model;

public class RegisterRequest {
    public final String email;
    public final String username;
    public final String full_name;
    public final String password;

    public RegisterRequest(String email, String username, String fullName, String password) {
        this.email = email;
        this.username = username;
        this.full_name = fullName;
        this.password = password;
    }
}
