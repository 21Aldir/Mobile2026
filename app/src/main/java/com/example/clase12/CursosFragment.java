package com.example.clase12;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.List;

public class CursosFragment extends Fragment {

    public CursosFragment() {
        super(R.layout.fragment_cursos);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        AppDatabase db = AppDatabase.getInstance(requireContext());
        ListView listCursos = view.findViewById(R.id.listCursos);

        new Thread(() -> {
            List<Curso> cursos = db.cursoDao().getAll();
            requireActivity().runOnUiThread(() ->
                listCursos.setAdapter(new CursoAdapter(requireContext(), cursos))
            );
        }).start();

        listCursos.setOnItemClickListener((parent, v, position, id) -> {
            Curso curso = (Curso) parent.getItemAtPosition(position);

            Bundle args = new Bundle();
            args.putInt("cursoId", curso.id);

            AlumnosFragment next = new AlumnosFragment();
            next.setArguments(args);

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainerView2, next)
                    .addToBackStack(null)
                    .commit();
        });
    }
}
