package com.itproger;

import java.util.Scanner;

public record LoopTasks(Scanner scanner) {

    public void multiplicationTable() {
        System.out.println("Multiplication Table:");
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }

    public void calculateFactorial() {
        System.out.print("Enter a number to calculate factorial: ");
        int number = scanner.nextInt();
        long factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        System.out.println(number + "! = " + factorial);
    }

    public void sumOfDigits() {
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int sum = 0;
        int tempNumber = Math.abs(number);

        while (tempNumber > 0) {
            sum += tempNumber % 10;
            tempNumber /= 10;
        }

        System.out.println("Sum of digits in " + number + " is: " + sum);
    }
}