package com.example.calculadora;

import org.junit.Assert;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculadoraUnitTest {

    @Test
    public void testOperationSuma() {
        ICalculadora calculadora = new CalculadoraImpl();
        Double result = calculadora.suma(5, 5);
        Assert.assertEquals(10, result, 0);
    }

    @Test
    public void testOperationResta() {
        ICalculadora calculadora = new CalculadoraImpl();
        Double result = calculadora.resta(10, 5);
        Assert.assertEquals(5, result, 0);
    }

    @Test
    public void testOperationMultiply() {
        ICalculadora calculadora = new CalculadoraImpl();
        Double result = calculadora.mult(5, 5);
        Assert.assertEquals(25, result, 0);
    }

    @Test
    public void testOperationDivision() {
        ICalculadora calculadora = new CalculadoraImpl();
        Double result = calculadora.div(5, 5);
        Assert.assertEquals(1, result, 0);
    }

    @Test
    public void testOperationDivisionEntrecero() {
        ICalculadora calculadora = new CalculadoraImpl();
        Double result = calculadora.mult(5, 0);
        Assert.assertEquals(0, result, 0);
    }
}