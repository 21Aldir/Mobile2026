package com.example.clase12;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface AsistenciaDao {
    @Query("SELECT * FROM Asistencia")
    List<Asistencia> getAll();

    @Query("SELECT * FROM Asistencia WHERE alumnoId = :alumnoId")
    List<Asistencia> getAsistenciasByAlumno(int alumnoId);

    @Insert
    long insert(Asistencia asistencia);
}
