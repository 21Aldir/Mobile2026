package com.example.calculadora;

import org.junit.Assert;
import org.junit.Test;

public class CalculadoraBuilderTest {

    @Test
    public void testBuilder() {
        // 1. Creamos el robot
        CalculadoraBuilder builder = new CalculadoraBuilder();

        // 2. Le damos la base (5 + 5)
        builder.addOperationInitial(
                new Operacion(5.0, 5.0, OperationType.ADD)
        );

        // 3. Le agregamos los vagones (* 5 y - 30)
        builder.addOperation(
                new OperacionMin(OperationType.MULT, 5.0)
        );

        builder.addOperation(
                new OperacionMin(OperationType.MINUS, 30.0)
        );

        // 4. Cerramos la caja
        CalculadoraInput input = builder.build();

        // 5. ¡Inspección de calidad!
        // Verificamos que la operación inicial no sea nula (que sí esté ahí)
        Assert.assertNotNull(input.operacionInicial);

        // También podrías verificar que la lista tenga 2 elementos
        Assert.assertEquals(2, input.operacions.size());

        // ¿El primer vagón tiene el número 5.0?
        Assert.assertEquals(5.0, input.operacions.get(0).getX(), 0);

        // ¿El primer vagón es una multiplicación?
        Assert.assertEquals(OperationType.MULT, input.operacions.get(0).getOperationType());

        // ¿La pieza inicial existe?
        Assert.assertNotNull(input.operacionInicial);
    }
}