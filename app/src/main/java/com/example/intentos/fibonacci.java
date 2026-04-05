package com.example.intentos;

import java.math.BigInteger;


public class fibonacci {
    public static String fibonacci(String num) {
        int n = Integer.parseInt(num);

        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;

        for (int i = 0; i < n; i++) {
            BigInteger temp = a;
            a = b;
            b = temp.add(b);
        }

        return a.toString();
    }
}