package com.example.clase12;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {Curso.class, Alumno.class, Asistencia.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract CursoDao cursoDao();
    public abstract AlumnoDao alumnoDao();
    public abstract AsistenciaDao asistenciaDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "asistencia_db"
            ).addCallback(new RoomDatabase.Callback() {
                @Override
                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                    super.onCreate(db);

                    db.execSQL("INSERT INTO Curso (nombre) VALUES ('Math')");
                    db.execSQL("INSERT INTO Alumno (nombre, cursoId) VALUES ('Josefina', 1)");
                    db.execSQL("INSERT INTO Alumno (nombre, cursoId) VALUES ('Mario', 1)");
                    db.execSQL("INSERT INTO Asistencia (alumnoId, fecha, estado) VALUES (1, '17 enero', 'presente')");
                    db.execSQL("INSERT INTO Asistencia (alumnoId, fecha, estado) VALUES (2, '17 enero', 'presente')");
                }
            }).build();
        }
        return instance;
    }
}
