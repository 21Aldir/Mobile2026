package mx.fca.aviones;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    Button btnNext;
    Button btnPrev;
    Button btnRandom;
    TextView txtPaso;
    TextView txtAviones;
    TextView txtColisiones;
    RecyclerView listaAviones;
    AvionAdapter adapter;
    Plano plano;
    Escenario escenario;

    int gridCols;
    int gridRows;
    int lastCellWidth = -1;
    int lastCellHeight = -1;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listaAviones  = findViewById(R.id.listaAviones);
        btnNext       = findViewById(R.id.btnNext);
        btnPrev       = findViewById(R.id.btnPrev);
        btnRandom     = findViewById(R.id.btnRandom);
        txtPaso       = findViewById(R.id.txtPaso);
        txtAviones    = findViewById(R.id.txtAviones);
        txtColisiones = findViewById(R.id.txtColisiones);

        listaAviones.setItemAnimator(null);
        listaAviones.setClipToPadding(false);

        cargarEscenarioRandom();

        adapter = new AvionAdapter(plano.buildCeldas(gridCols, gridRows));
        listaAviones.setAdapter(adapter);
        listaAviones.setLayoutManager(new GridLayoutManager(this, gridCols));
        listaAviones.addOnLayoutChangeListener((v, left, top, right, bottom,
                                                oldLeft, oldTop, oldRight, oldBottom) -> updateCellSize());
        listaAviones.post(() -> {
            updateCellSize();
            updateUI();
        });
        updateUI();

        btnNext.setOnClickListener(v -> {
            plano = plano.next();
            updateUI();
        });

        btnPrev.setOnClickListener(v -> {
            plano = plano.prev();
            updateUI();
        });

        btnRandom.setOnClickListener(v -> cargarEscenarioRandom());
    }

    private void cargarEscenarioRandom() {
        ArrayList<Escenario> escenarios = Aerolineas.getEscenarios();
        Collections.shuffle(escenarios);
        escenario = escenarios.get(0);
        gridCols = escenario.cols;
        gridRows = escenario.rows;
        plano = Planificador.crearRutaInicial(escenario);
        listaAviones.setLayoutManager(new GridLayoutManager(this, gridCols));
        resetGridSizing();
        updateCellSize();
        if (adapter != null) {
            updateUI();
        }
    }

    private void updateUI() {
        adapter = new AvionAdapter(plano.buildCeldas(gridCols, gridRows));
        adapter.setCellSize(lastCellWidth, lastCellHeight);
        listaAviones.setAdapter(adapter);
        txtPaso.setText(escenario.nombre + " | " + gridCols + "x" + gridRows + " | Paso: " + plano.noPaso);
        txtAviones.setText("Aviones: " + plano.getNumeroAviones());
        txtColisiones.setText("Colisiones: " + plano.getNumeroColisiones());
        btnNext.setEnabled(!plano.aviones.isEmpty());
    }

    private void updateCellSize() {
        if (adapter == null) {
            return;
        }

        int availableWidth = listaAviones.getWidth();
        int availableHeight = listaAviones.getHeight();
        if (availableWidth <= 0 || availableHeight <= 0 || gridCols <= 0 || gridRows <= 0) {
            return;
        }

        int cellWidth = Math.max(1, availableWidth / gridCols);
        int cellHeight = Math.max(1, availableHeight / gridRows);
        adapter.setCellSize(cellWidth, cellHeight);

        if (cellWidth == lastCellWidth && cellHeight == lastCellHeight) {
            return;
        }

        lastCellWidth = cellWidth;
        lastCellHeight = cellHeight;
    }

    private void resetGridSizing() {
        lastCellWidth = -1;
        lastCellHeight = -1;
        listaAviones.setPadding(0, 0, 0, 0);
    }
}
