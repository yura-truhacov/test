
package com.itproger;

public class ConditionTasks {

    public String checkEvenOdd(int number) {
        return number % 2 == 0 ? number + " is even." : number + " is odd.";
    }

    public String checkLeapYear(int year) {
        boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        return year + (leap ? " is a leap year." : " is not a leap year.");
    }

    public String simpleCalculator(double num1, char operator, double num2) {
        double result;
        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/':
                if (num2 == 0) return "Error: Division by zero!";
                result = num1 / num2; break;
            default: return "Invalid operator!";
        }
        return String.format("%.2f %c %.2f = %.2f", num1, operator, num2, result);
    }
}