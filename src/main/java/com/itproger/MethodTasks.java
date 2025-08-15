package com.itproger;

import java.util.Scanner;

public record MethodTasks(Scanner scanner) {


    public void checkPalindrome() {
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        if (isPalindrome(word)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }

    private boolean isPalindrome(String word) {
        word = word.toLowerCase();
        int left = 0, right = word.length() - 1;
        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    public void calculateGCD() {
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();

        int gcd = calculateGCDRecursive(a, b);
        System.out.println("GCD of " + a + " and " + b + " is: " + gcd);
    }

    private int calculateGCDRecursive(int a, int b) {
        if (b == 0) return a;
        return calculateGCDRecursive(b, a % b);
    }

    public void bubbleSort() {
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.print("Original array: ");
        printArray(arr);

        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.print("Sorted array: ");
        printArray(arr);
    }

    private void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}