package mx.fca.aviones;

import java.util.ArrayList;

public class Planificador {

    public static Plano crearRutaInicial(Escenario escenario) {
        ArrayList<Avion> aviones = new ArrayList<>(escenario.aviones);
        Plano planoInicial = new Plano(0, aviones, new ArrayList<>(), 0, escenario.cols, escenario.rows);
        Analizador.inicializa(planoInicial);
        return planoInicial;
    }
}
