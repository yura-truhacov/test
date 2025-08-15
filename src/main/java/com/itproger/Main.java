package com.itproger;

import java.util.Scanner;

public class Main {
    public static String[] args;

    static void main(String[] args) {
        Main.args = args;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Java Learning Tasks =====");
            System.out.println("1. Basic Syntax Tasks");
            System.out.println("2. Condition Tasks");
            System.out.println("3. Loop Tasks");
            System.out.println("4. Array Tasks");
            System.out.println("5. Method Tasks");
            System.out.println("6. OOP Tasks");
            System.out.println("0. Exit");
            System.out.print("Choose a category (0-6): ");

            int category = scanner.nextInt();
            scanner.nextLine();

            switch (category) {
                case 1:
                    basicSyntaxMenu(scanner);
                    break;
                case 2:
                    conditionTasksMenu(scanner);
                    break;
                case 3:
                    loopTasksMenu(scanner);
                    break;
                case 4:
                    arrayTasksMenu(scanner);
                    break;
                case 5:
                    methodTasksMenu(scanner);
                    break;
                case 6:
                    oopTasksMenu(scanner);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void basicSyntaxMenu(Scanner scanner) {
        BasicSyntaxTasks tasks = new BasicSyntaxTasks(scanner);

        System.out.println("\n===== Basic Syntax Tasks =====");
        System.out.println("1. Greet User");
        System.out.println("2. Calculate Circle Area");
        System.out.println("3. Temperature Conversion");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                tasks.greetUser();
                break;
            case 2:
                tasks.calculateCircleArea();
                break;
            case 3:
                tasks.temperatureConversion();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void conditionTasksMenu(Scanner scanner) {
        ConditionTasks tasks = new ConditionTasks(scanner);

        System.out.println("\n===== Condition Tasks =====");
        System.out.println("1. Check Even/Odd");
        System.out.println("2. Check Leap Year");
        System.out.println("3. Simple Calculator");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                tasks.checkEvenOdd();
                break;
            case 2:
                tasks.checkLeapYear();
                break;
            case 3:
                tasks.simpleCalculator();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void loopTasksMenu(Scanner scanner) {
        LoopTasks tasks = new LoopTasks(scanner);

        System.out.println("\n===== Loop Tasks =====");
        System.out.println("1. Multiplication Table");
        System.out.println("2. Calculate Factorial");
        System.out.println("3. Sum of Digits");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                tasks.multiplicationTable();
                break;
            case 2:
                tasks.calculateFactorial();
                break;
            case 3:
                tasks.sumOfDigits();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void arrayTasksMenu(Scanner scanner) {
        ArrayTasks tasks = new ArrayTasks(scanner);

        System.out.println("\n===== Array Tasks =====");
        System.out.println("1. Find Min and Max");
        System.out.println("2. Reverse Array");
        System.out.println("3. Count Element Occurrences");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                tasks.findMinMax();
                break;
            case 2:
                tasks.reverseArray();
                break;
            case 3:
                tasks.countElementOccurrences();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void methodTasksMenu(Scanner scanner) {
        MethodTasks tasks = new MethodTasks(scanner);

        System.out.println("\n===== Method Tasks =====");
        System.out.println("1. Check Palindrome");
        System.out.println("2. Calculate GCD");
        System.out.println("3. Bubble Sort");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                tasks.checkPalindrome();
                break;
            case 2:
                tasks.calculateGCD();
                break;
            case 3:
                tasks.bubbleSort();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void oopTasksMenu(Scanner scanner) {
        System.out.println("\n===== OOP Tasks =====");
        System.out.println("1. Car");
        System.out.println("2. Bank Account");
        System.out.println("3. Rectangle");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                OOPTasks.Car car = new OOPTasks.Car("Toyota", 2020);
                System.out.println("Car: " + car.getBrand() + ", Year: " + car.getYear());
                car.drive(100);
                break;
            case 2:
                OOPTasks.BankAccount account = new OOPTasks.BankAccount(1000);
                account.deposit(500);
                account.withdraw(200);
                System.out.println("Final Balance: $" + account.getBalance());
                break;
            case 3:
                OOPTasks.Rectangle rect = new OOPTasks.Rectangle(5, 3);
                rect.printDetails();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

}