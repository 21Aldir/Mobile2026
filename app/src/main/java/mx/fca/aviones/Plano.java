package mx.fca.aviones;

import android.util.Log;

import java.util.ArrayList;

public class Plano {

    public ArrayList<Avion> aviones;
    public ArrayList<Colision> colisiones;
    public int col;   // max x index present in this step
    public int row;   // max y index present in this step
    public int noPaso;
    public int totalColisiones;
    public int gridCols;
    public int gridRows;

    Plano(int noPaso, ArrayList<Avion> aviones, ArrayList<Colision> colisiones) {
        this(noPaso, aviones, colisiones, colisiones.size(), 0, 0);
    }

    Plano(int noPaso, ArrayList<Avion> aviones, ArrayList<Colision> colisiones,
          int totalColisiones, int gridCols, int gridRows) {
        this.noPaso = noPaso;
        this.aviones = aviones;
        this.colisiones = colisiones;
        this.totalColisiones = totalColisiones;
        this.gridCols = gridCols;
        this.gridRows = gridRows;

        int tmpX = 0;
        int tmpY = 0;
        for (Avion avion : aviones) {
            if (avion.x > tmpX) tmpX = avion.x;
            if (avion.y > tmpY) tmpY = avion.y;  // fixed: was avion.y > tmpX
        }
        col = tmpX;
        row = tmpY;

        Log.i("Plano col", String.valueOf(col));
        Log.i("Plano row", String.valueOf(row));
    }

    public Plano next() {
        if (aviones.isEmpty()) return this;
        return Analizador.next(noPaso + 1, this);  // fixed: no longer mutates this.noPaso
    }

    public Plano prev() {
        if (noPaso <= 0) return this;
        return Analizador.prev(noPaso - 1);
    }

    public int getNumeroColisiones() {
        return totalColisiones;
    }

    public int getNumeroAviones() {
        return aviones.size();
    }

    /** Build a flat list of cells for the grid (row-major order: y * cols + x). */
    public ArrayList<Celda> buildCeldas(int cols, int rows) {
        ArrayList<Celda> celdas = new ArrayList<>(cols * rows);
        for (int i = 0; i < cols * rows; i++) {
            celdas.add(new Celda());
        }
        // Place collisions first (they take visual priority)
        for (Colision c : colisiones) {
            int idx = c.y * cols + c.x;
            if (idx >= 0 && idx < celdas.size()) {
                celdas.set(idx, new Celda(c));
            }
        }
        // Place planes where no collision already exists
        for (Avion a : aviones) {
            int idx = a.y * cols + a.x;
            if (idx >= 0 && idx < celdas.size() && celdas.get(idx).tipo == Celda.Tipo.VACIA) {
                celdas.set(idx, new Celda(a));
            }
        }
        return celdas;
    }
}
