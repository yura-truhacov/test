package com.itproger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class NameSorter {

    private static String[] args;

    static void main(String[] args) {
        NameSorter.args = args;

        ArrayList<String> names = new ArrayList<>();


        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter a name (or press Enter to finish):");
            String name = scanner.nextLine();

            if (name.isEmpty()) {
                break;
            }

            names.add(name);
        }

        Collections.sort(names);

        System.out.println("\nSorted Names:");
        for (String name : names) {
            System.out.println(name);
        }

        scanner.close();
    }
}