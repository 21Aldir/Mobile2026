package com.example.calculadora;
import java.util.ArrayList;

public class CalculadoraBuilder {
    // 1. IMPORTANTE: Debe ser tipo 'Operacion' para que coincida con el Input
    private Operacion operacionInicial;
    private ArrayList<OperacionMin> operaciones = new ArrayList<>();

    public CalculadoraBuilder() {}

    // 2. Aquí también cambiamos a 'Operacion'
    public CalculadoraBuilder addOperationInitial(Operacion operacion) {
        this.operacionInicial = operacion;
        return this;
    }

    public CalculadoraBuilder addOperation(OperacionMin operacion) {
        this.operaciones.add(operacion);
        return this;
    }

    public CalculadoraInput build() {
        // Ahora sí: Operacion + ArrayList<OperacionMin> coinciden con el constructor
        return new CalculadoraInput(operacionInicial, operaciones);
    }
}