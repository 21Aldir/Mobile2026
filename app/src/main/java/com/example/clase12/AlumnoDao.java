package com.example.clase12;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface AlumnoDao {
    @Query("SELECT * FROM Alumno")
    List<Alumno> getAll();

    @Query("SELECT * FROM Alumno WHERE cursoId = :cursoId")
    List<Alumno> getAlumnosByCurso(int cursoId);

    @Insert
    long insert(Alumno alumno);
}
