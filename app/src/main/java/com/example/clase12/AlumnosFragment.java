package com.example.clase12;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.List;

public class AlumnosFragment extends Fragment {

    public AlumnosFragment() {
        super(R.layout.fragment_alumnos);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int cursoId = requireArguments().getInt("cursoId");
        AppDatabase db = AppDatabase.getInstance(requireContext());
        ListView listAlumnos = view.findViewById(R.id.listAlumnos);

        new Thread(() -> {
            List<Alumno> alumnos = db.alumnoDao().getAlumnosByCurso(cursoId);
            requireActivity().runOnUiThread(() ->
                listAlumnos.setAdapter(new AlumnoAdapter(requireContext(), alumnos))
            );
        }).start();

        listAlumnos.setOnItemClickListener((parent, v, position, id) -> {
            Alumno alumno = (Alumno) parent.getItemAtPosition(position);

            Bundle args = new Bundle();
            args.putInt("alumnoId", alumno.id);

            AsistenciasFragment next = new AsistenciasFragment();
            next.setArguments(args);

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainerView2, next)
                    .addToBackStack(null)
                    .commit();
        });
    }
}
