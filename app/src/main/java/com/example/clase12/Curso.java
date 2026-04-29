package com.example.clase12;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Curso {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String nombre;

    @Override
    public String toString() {
        return nombre;
    }
}
