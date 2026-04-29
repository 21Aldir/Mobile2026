package com.example.clase12;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface CursoDao {
    @Query("SELECT * FROM Curso")
    List<Curso> getAll();

    @Insert
    long insert(Curso curso);
}
