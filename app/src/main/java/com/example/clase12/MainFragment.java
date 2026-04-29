package com.example.clase12;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.List;

public class MainFragment extends Fragment {

    private AppDatabase db;
    private ListView listCursos, listAlumnos, listAsistencias;

    public MainFragment() {
        super(R.layout.fragment_main);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = AppDatabase.getInstance(requireContext());

        listCursos = view.findViewById(R.id.listCursos);
        listAlumnos = view.findViewById(R.id.listAlumnos);
        listAsistencias = view.findViewById(R.id.listAsistencias);

        loadCursos();

        listCursos.setOnItemClickListener((parent, v, position, id) -> {
            Curso curso = (Curso) parent.getItemAtPosition(position);
            loadAlumnos(curso.id);
        });

        listAlumnos.setOnItemClickListener((parent, v, position, id) -> {
            Alumno alumno = (Alumno) parent.getItemAtPosition(position);
            loadAsistencias(alumno.id);
        });
    }

    private void loadCursos() {
        new Thread(() -> {
            List<Curso> cursos = db.cursoDao().getAll();
            requireActivity().runOnUiThread(() ->
                listCursos.setAdapter(new CursoAdapter(requireContext(), cursos))
            );
        }).start();
    }

    private void loadAlumnos(int cursoId) {
        new Thread(() -> {
            List<Alumno> alumnos = db.alumnoDao().getAlumnosByCurso(cursoId);
            requireActivity().runOnUiThread(() ->
                listAlumnos.setAdapter(new AlumnoAdapter(requireContext(), alumnos))
            );
        }).start();
    }

    private void loadAsistencias(int alumnoId) {
        new Thread(() -> {
            List<Asistencia> asistencias = db.asistenciaDao().getAsistenciasByAlumno(alumnoId);
            requireActivity().runOnUiThread(() ->
                listAsistencias.setAdapter(new AsistenciaAdapter(requireContext(), asistencias))
            );
        }).start();
    }
}
