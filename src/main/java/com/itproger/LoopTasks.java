package com.itproger;

public class LoopTasks {

    public void multiplicationTable() {
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }

    public long calculateFactorial(int number) {
        if (number < 0) throw new IllegalArgumentException("No factorial for negative");
        long factorial = 1;
        for (int i = 1; i <= number; i++) factorial *= i;
        return factorial;
    }

    public int sumOfDigits(int number) {
        int sum = 0, n = Math.abs(number);
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}