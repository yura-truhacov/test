package com.itproger;

public class FactorialCalculator {
    public long calculateFactorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Факторіал не визначений для від’ємних чисел");
        long fact = 1;
        for (int i = 2; i <= n; i++) fact *= i;
        return fact;
    }
}