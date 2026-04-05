package com.example.calculadora;

import android.os.Bundle;
import android.util.Log;
import android.app.Activity;

public class MainActivity extends Activity {

    ViewModel viewModel = new ViewModel();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CalculadoraImpl calc = new CalculadoraImpl();

        double r = calc.makeOp(OperationType.ADD, 10, 100);
        r = calc.makeOp(OperationType.ADD, r, 100);
        r = calc.makeOperation(OperationType.ADD, r, 10);
        Log.d("CALC", "Resultado: " + r);

        Log.d("CALC", "161/100 = " + calc.makeOp(OperationType.DIV, 161, 100));
        Log.d("CALC", "161+100 = " + calc.makeOp(OperationType.ADD, 161, 100));
    }
}