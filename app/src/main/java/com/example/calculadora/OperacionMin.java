package com.example.calculadora;

public class OperacionMin {

    OperationType operationType;

    Double x;

    public OperacionMin(OperationType operationType, Double x) {
        this.operationType = operationType;
        this.x = x;
    }
    // Esta es la ventanita para ver el número x
    public Double getX() {
        return this.x;
    }

    // Esta es la ventanita para ver el tipo (SUMA, MULT, etc.)
    public OperationType getOperationType() {
        return this.operationType;
    }
}
