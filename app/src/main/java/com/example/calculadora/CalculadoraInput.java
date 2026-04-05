package com.example.calculadora;
import java.util.ArrayList;

public class CalculadoraInput {
    // 1. Esta es la "grande" (Operacion)
    Operacion operacionInicial;

    // 2. Esta es la lista de las "chiquitas" (OperacionMin)
    ArrayList<OperacionMin> operacions;

    // El constructor debe recibir exactamente esos dos tipos
    public CalculadoraInput(Operacion operacionInicial, ArrayList<OperacionMin> operacions) {
        this.operacionInicial = operacionInicial;
        this.operacions = operacions;
    }
}