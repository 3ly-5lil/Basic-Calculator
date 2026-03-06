package org.ak;

import java.util.Scanner;

/**
 * the entry point to the application
 */
public class Main {
    static void main() {
        System.out.println("Welcome to the Basic Calculation program");
        System.out.println("########################################");

        System.out.println("1: Addition");
        System.out.println("2: Subtraction");
        System.out.println("3: Multiplication");
        System.out.println("4: Division");

        System.out.print("Select Operation number [1-4]: ");
        Scanner sc = new Scanner(System.in);

        int op = sc.nextInt();

        System.out.print("the first number: ");
        int a = sc.nextInt();

        System.out.print("the second number: ");
        int b = sc.nextInt();

        Calculator calculator = new Calculator();

        switch (op) {
            case 1 -> System.out.printf("the result: %d", calculator.add(a, b));

            case 2 -> System.out.printf("the result: %d", calculator.sub(a, b));

            case 3 -> System.out.printf("the result: %d", calculator.multiply(a, b));

            case 4 -> System.out.printf("the result: %d", calculator.divide(a, b));

            default -> System.out.println("Operation not supported");
        }
    }
}
