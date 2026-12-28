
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
//palindrome
    public boolean isPalindrome(String value) {
        if (value == null) {
            return false;
        }

        String normalized = value.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
