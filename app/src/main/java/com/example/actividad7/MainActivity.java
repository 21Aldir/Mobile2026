package com.example.actividad7;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    MiAdaptador adaptador;
    Button miButton;
    EditText miInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 1. Esto se queda igual para el diseño
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 2. BUSCAR LAS VISTAS (Importante: hacerlo antes de la red)
        miButton = findViewById(R.id.button);
        miInput = findViewById(R.id.textInputEditText);
        recyclerView = findViewById(R.id.my_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 3. CARGAR LOS DATOS
        MiCliente miCliente = new MiCliente();

        AsyncTask.execute(() -> {
            ArrayList<Personaje> misDatos = miCliente.getElements();
            runOnUiThread(() -> {
                adaptador = new MiAdaptador(misDatos);
                recyclerView.setAdapter(adaptador);
            });
        });

        // 4. LÓGICA DEL BOTÓN
        miButton.setOnClickListener(v -> {
            if (!miInput.getText().toString().isEmpty()){
                String nombreNuevo = miInput.getText().toString();
                // Creamos un personaje temporal para ver que se agregue
                Personaje nuevo = new Personaje(nombreNuevo, "Sin descripción", "", 0, 0);

                if (adaptador != null) {
                    adaptador.addElemento(nuevo);
                    miInput.setText(""); // Limpiamos el cuadro de texto
                }
            }
        });
    }
}