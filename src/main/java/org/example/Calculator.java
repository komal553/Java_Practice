
package org.example;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public String concatenate(String first, String second) {
        return first + second;
    }

    public String toUpperCase(String value) {
        return value.toUpperCase();
    }

    public String toLowerCase(String value) {
        return value.toLowerCase();
    }
}
