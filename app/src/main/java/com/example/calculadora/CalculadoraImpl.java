package com.example.calculadora;

public class CalculadoraImpl implements ICalculadora {

    @Override
    public Double suma(double x, double y) { return x + y; }
    @Override
    public Double resta(double x, double y) { return x - y; }
    @Override
    public Double mult(double x, double y) { return x * y; }
    @Override
    public Double div(double x, double y) {
        if (y == 0) throw new ArithmeticException("División entre cero");
        return x / y;
    }

    public double makeOp(OperationType type, double x, double y) {
        switch (type) {
            case ADD:   return suma(x, y);
            case MINUS: return resta(x, y);
            case MULT:  return mult(x, y);
            case DIV:   return div(x, y);
            default:    return 0.0;
        }
    }

    public double makeOperation(OperationType type, double x, double y) {
        return makeOp(type, x, y);
    }
}