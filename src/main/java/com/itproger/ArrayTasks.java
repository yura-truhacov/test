
package com.itproger;

public class ArrayTasks {

    public int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int num : arr) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        return new int[]{min, max};
    }

    public int[] reverseArray(int[] arr) {
        int size = arr.length;
        int[] reversed = new int[size];
        for (int i = 0; i < size; i++) {
            reversed[i] = arr[size - 1 - i];
        }
        return reversed;
    }

    public int countElementOccurrences(int[] arr, int element) {
        int count = 0;
        for (int num : arr) if (num == element) count++;
        return count;
    }
}