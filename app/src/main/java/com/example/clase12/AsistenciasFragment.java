package com.example.clase12;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.List;

public class AsistenciasFragment extends Fragment {

    public AsistenciasFragment() {
        super(R.layout.fragment_asistencias);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int alumnoId = requireArguments().getInt("alumnoId");
        AppDatabase db = AppDatabase.getInstance(requireContext());
        ListView listAsistencias = view.findViewById(R.id.listAsistencias);

        new Thread(() -> {
            List<Asistencia> asistencias = db.asistenciaDao().getAsistenciasByAlumno(alumnoId);
            requireActivity().runOnUiThread(() ->
                listAsistencias.setAdapter(new AsistenciaAdapter(requireContext(), asistencias))
            );
        }).start();
    }
}
