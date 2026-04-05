package com.example.calculadora;

import org.junit.Assert;
import org.junit.Test;

public class ViewModelTest {

    @Test
    public void testMakeOperationSuma() {
        ViewModel viewModel = new ViewModel();
        Operacion operacion = new Operacion(5.0, 5.0, OperationType.ADD);
        Double resultado = viewModel.makeOperation(operacion);
        Assert.assertNotNull(resultado);
        Assert.assertEquals(10.0, resultado, 0.0);
    }

    @Test
    public void testMakeOperationResta() {
        ViewModel viewModel = new ViewModel();
        Operacion operacion = new Operacion(5.0, 5.0, OperationType.MINUS);
        Double resultado = viewModel.makeOperation(operacion);
        Assert.assertNotNull(resultado);
        Assert.assertEquals(0.0, resultado, 0.0);
    }

    @Test
    public void testMakeOperationMultiplicacion() {
        ViewModel viewModel = new ViewModel();
        Operacion operacion = new Operacion(5.0, 5.0, OperationType.MULT);
        Double resultado = viewModel.makeOperation(operacion);
        Assert.assertNotNull(resultado);
        Assert.assertEquals(25.0, resultado, 0.0);
    }

    @Test
    public void testMakeOperationDivision() {
        ViewModel viewModel = new ViewModel();
        Operacion operacion = new Operacion(10.0, 2.0, OperationType.DIV);
        Double resultado = viewModel.makeOperation(operacion);
        Assert.assertNotNull(resultado);
        Assert.assertEquals(5.0, resultado, 0.0);
    }
}