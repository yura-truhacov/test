package com.itproger;

public class BasicSyntaxTasks {

    public String greetUser(String name) {
        return "Hello, " + name + "!";
    }

    public double calculateCircleArea(double radius) {
        return Math.PI * radius * radius;
    }

    public double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}