package com.itproger;

public class OOPTasks {

    public static class Car {
        private final String brand;
        private final int year;
        private int mileage;

        public Car(String brand, int year) {
            this.brand = brand;
            this.year = year;
            this.mileage = 0;
        }

        public void drive(int km) {
            mileage += km;
            System.out.println(brand + " drove " + km + " km. Total mileage: " + mileage);
        }

        public String getBrand() { return brand; }
        public int getYear() { return year; }
    }

    public static class BankAccount {
        private double balance;

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: $" + amount + ". New balance: $" + balance);
            } else {
                System.out.println("Invalid deposit amount.");
            }
        }

        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount + ". New balance: $" + balance);
            } else {
                System.out.println("Insufficient funds or invalid withdrawal amount.");
            }
        }

        public double getBalance() {
            return balance;
        }
    }

    public static class Rectangle {
        private final double width;
        private final double height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        public double calculateArea() {
            return width * height;
        }

        public double calculatePerimeter() {
            return 2 * (width + height);
        }

        public void printDetails() {
            System.out.println("Width: " + width + ", Height: " + height);
            System.out.println("Area: " + calculateArea());
            System.out.println("Perimeter: " + calculatePerimeter());
        }
    }
}