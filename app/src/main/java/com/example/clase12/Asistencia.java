package com.example.clase12;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Asistencia {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int alumnoId;
    public String fecha;
    public String estado;

    @Override
    public String toString() {
        return fecha + " - " + estado;
    }
}
