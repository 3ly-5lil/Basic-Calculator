package org.ak;

/**
 * Calculator class to handle basic Calculations
 */
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public double sub(double a, double b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * @throws ArithmeticException when divide by 0
     */
    public int divide(int a, int b) throws ArithmeticException {
        return a / b;
    }

    /**
     * @throws ArithmeticException when divide by 0
     */
    public double divide(double a, double b) throws ArithmeticException {
        return a / b;
    }
}
