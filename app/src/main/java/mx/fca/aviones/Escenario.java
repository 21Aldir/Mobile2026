package mx.fca.aviones;

import java.util.ArrayList;

public class Escenario {
    public String nombre;
    public ArrayList<Avion> aviones;
    public int cols;
    public int rows;

    public Escenario(String nombre, int cols, int rows, ArrayList<Avion> aviones) {
        this.nombre = nombre;
        this.cols = cols;
        this.rows = rows;
        this.aviones = aviones;
    }
}
