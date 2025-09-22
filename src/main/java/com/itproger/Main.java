package com.itproger;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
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
            scanner.nextLine(); // Очищуємо буфер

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
                    scanner.close();
                    return; // Вихід з main
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void basicSyntaxMenu(Scanner scanner) {
        BasicSyntaxTasks tasks = new BasicSyntaxTasks();

        System.out.println("\n===== Basic Syntax Tasks =====");
        System.out.println("1. Greet User");
        System.out.println("2. Calculate Circle Area");
        System.out.println("3. Temperature Conversion");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter your name: ");
                String name = scanner.nextLine();
                System.out.println(tasks.greetUser(name));
                break;
            case 2:
                System.out.print("Enter radius: ");
                double radius = scanner.nextDouble();
                System.out.printf("Circle area: %.2f\n", tasks.calculateCircleArea(radius));
                break;
            case 3:
                System.out.print("Choose conversion type (1:CtoF, 2:FtoC): ");
                int convType = scanner.nextInt();
                if (convType == 1) {
                    System.out.print("Enter Celsius: ");
                    double celsius = scanner.nextDouble();
                    System.out.printf("%.2f°C = %.2f°F\n", celsius, tasks.celsiusToFahrenheit(celsius));
                } else if (convType == 2) {
                    System.out.print("Enter Fahrenheit: ");
                    double fahrenheit = scanner.nextDouble();
                    System.out.printf("%.2f°F = %.2f°C\n", fahrenheit, tasks.fahrenheitToCelsius(fahrenheit));
                } else {
                    System.out.println("Invalid conversion type.");
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void conditionTasksMenu(Scanner scanner) {
        ConditionTasks tasks = new ConditionTasks();

        System.out.println("\n===== Condition Tasks =====");
        System.out.println("1. Check Even/Odd");
        System.out.println("2. Check Leap Year");
        System.out.println("3. Simple Calculator");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter a number: ");
                int number = scanner.nextInt();
                System.out.println(tasks.checkEvenOdd(number));
                break;
            case 2:
                System.out.print("Enter a year: ");
                int year = scanner.nextInt();
                System.out.println(tasks.checkLeapYear(year));
                break;
            case 3:
                System.out.print("Enter first number: ");
                double num1 = scanner.nextDouble();
                System.out.print("Enter operator (+, -, *, /): ");
                char operator = scanner.next().charAt(0);
                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();
                System.out.println(tasks.simpleCalculator(num1, operator, num2));
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void loopTasksMenu(Scanner scanner) {
        LoopTasks tasks = new LoopTasks();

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
                System.out.print("Enter a number to calculate factorial: ");
                int number = scanner.nextInt();
                try {
                    long factorial = tasks.calculateFactorial(number);
                    System.out.println("Factorial of " + number + " = " + factorial);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;
            case 3:
                System.out.print("Enter a number: ");
                int num = scanner.nextInt();
                System.out.println("Sum of digits: " + tasks.sumOfDigits(num));
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void arrayTasksMenu(Scanner scanner) {
        ArrayTasks tasks = new ArrayTasks();

        System.out.println("\n===== Array Tasks =====");
        System.out.println("1. Find Min and Max");
        System.out.println("2. Reverse Array");
        System.out.println("3. Count Element Occurrences");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter array size: ");
                int size1 = scanner.nextInt();
                int[] arr1 = new int[size1];
                System.out.println("Enter array elements:");
                for (int i = 0; i < size1; i++) {
                    arr1[i] = scanner.nextInt();
                }
                int[] minMax = tasks.findMinMax(arr1);
                System.out.println("Min: " + minMax[0] + ", Max: " + minMax[1]);
                break;
            case 2:
                System.out.print("Enter array size: ");
                int size2 = scanner.nextInt();
                int[] arr2 = new int[size2];
                System.out.println("Enter array elements:");
                for (int i = 0; i < size2; i++) {
                    arr2[i] = scanner.nextInt();
                }
                int[] reversed = tasks.reverseArray(arr2);
                System.out.print("Reversed array: ");
                for (int val : reversed) System.out.print(val + " ");
                System.out.println();
                break;
            case 3:
                System.out.print("Enter array size: ");
                int size3 = scanner.nextInt();
                int[] arr3 = new int[size3];
                System.out.println("Enter array elements:");
                for (int i = 0; i < size3; i++) {
                    arr3[i] = scanner.nextInt();
                }
                System.out.print("Enter element to count: ");
                int element = scanner.nextInt();
                System.out.println("Count: " + tasks.countElementOccurrences(arr3, element));
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void methodTasksMenu(Scanner scanner) {
        MethodTasks tasks = new MethodTasks();

        System.out.println("\n===== Method Tasks =====");
        System.out.println("1. Check Palindrome");
        System.out.println("2. Calculate GCD");
        System.out.println("3. Bubble Sort");
        System.out.print("Choose a task (1-3): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter a word: ");
                String word = scanner.nextLine();
                System.out.println(tasks.checkPalindrome(word) ? "Palindrome" : "Not palindrome");
                break;
            case 2:
                System.out.print("Enter first number: ");
                int a = scanner.nextInt();
                System.out.print("Enter second number: ");
                int b = scanner.nextInt();
                System.out.println("GCD: " + tasks.calculateGCD(a, b));
                break;
            case 3:
                System.out.print("Enter array size: ");
                int size = scanner.nextInt();
                int[] arr = new int[size];
                System.out.println("Enter array elements:");
                for (int i = 0; i < size; i++) {
                    arr[i] = scanner.nextInt();
                }
                tasks.bubbleSort(arr);
                System.out.print("Sorted array: ");
                for (int val : arr) System.out.print(val + " ");
                System.out.println();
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
