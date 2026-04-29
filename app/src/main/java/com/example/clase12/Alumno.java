package com.example.clase12;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Alumno {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String nombre;
    public int cursoId;

    @Override
    public String toString() {
        return nombre;
    }
}
