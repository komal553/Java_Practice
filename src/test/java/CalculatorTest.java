
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void addReturnSum() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void subtractReturnDifference() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void multiplyReturnProduct() {
        assertEquals(15, calculator.multiply(5, 3));
    }

    @Test
    void divideReturnQuotient() {
        assertEquals(2.0, calculator.divide(6, 3), 0.001);
    }

    @Test
    void concatenateReturnsCombinedString() {
        assertEquals("HelloWorld",
                calculator.concatenate("Hello", "World"));
    }

    @Test
    void toUpperCaseReturnsUppercaseString() {
        assertEquals("HELLO", calculator.toUpperCase("Hello"));
    }

    @Test
    void toLowerCaseReturnsLowercaseString() {
        assertEquals("hello", calculator.toLowerCase("Hello"));
    }

    @Test
    void isPalindromeRecognizesPalindrome() {
        assertTrue(calculator.isPalindrome("Madam"));
        assertTrue(calculator.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void isPalindromeRejectsNonPalindrome() {
        assertFalse(calculator.isPalindrome("calculator"));
    }
}
git remote -v