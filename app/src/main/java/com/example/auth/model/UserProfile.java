package com.example.auth.model;

public class UserProfile {
    public final int serverId;
    public final String email;
    public final String username;
    public final String fullName;
    public final boolean isActive;
    public final boolean isAdmin;
    public final String createdAt;

    public UserProfile(int serverId, String email, String username, String fullName,
                       boolean isActive, boolean isAdmin, String createdAt) {
        this.serverId  = serverId;
        this.email     = email;
        this.username  = username;
        this.fullName  = fullName;
        this.isActive  = isActive;
        this.isAdmin   = isAdmin;
        this.createdAt = createdAt;
    }
}
