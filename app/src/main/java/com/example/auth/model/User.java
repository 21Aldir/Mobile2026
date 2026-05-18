package com.example.auth.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int serverId;        // id que devuelve la API
    public String nombre;
    public String apellidoPrimero;
    public String apellidoSegundo;
    public String fullName;
    public String email;
    public String correo;
    public String username;
    public String password;
    public boolean isActive;
    public boolean isAdmin;
    public String createdAt;
}
