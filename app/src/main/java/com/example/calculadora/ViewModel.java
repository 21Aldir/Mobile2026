package com.example.calculadora;

public class ViewModel {

    private ICalculadora calculadora = new CalculadoraImpl();

    ViewModel() {}

    Double makeOperation(Operacion[] operations) {
        Double cache = 0.0;
        for (Operacion operation : operations) {
            cache += makeOperation(operation);
        }
        return cache;
    }


    Double makeOperation(Operacion operacion) {
        switch (operacion.getType()) {
            case ADD:  return calculadora.suma(operacion.x, operacion.y);
            case MINUS: return calculadora.resta(operacion.x, operacion.y);
            case MULT:  return calculadora.mult(operacion.x, operacion.y);
            case DIV:   return calculadora.div(operacion.x, operacion.y);
            default:    return 0.0;
        }
    }
}