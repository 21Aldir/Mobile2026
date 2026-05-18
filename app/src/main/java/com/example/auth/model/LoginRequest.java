package com.example.auth.model;

public class LoginRequest {
    public final String login;
    public final String password;

    public LoginRequest(String login, String password) {
        this.login = login;
        this.password = password;
    }
}
