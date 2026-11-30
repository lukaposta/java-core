package testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculatorTest {

    @Test
    void shouldAddTwoNumbers() {
        int result = Calculator.add(2, 3);

        assertEquals(5, result);
    }

    @Test
    void shouldAddNegativeNumbers() {
        int result = Calculator.add(-5, -3);

        assertEquals(-8, result);
    }

    @Test
    void shouldAddZero() {
        int result = Calculator.add(10, 0);

        assertEquals(10, result);
    }

    @Test
    void shouldReturnTrueForEvenNumber() {
        boolean result = Calculator.isEven(8);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForOddNumber() {
        boolean result = Calculator.isEven(7);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForZero() {
        boolean result = Calculator.isEven(0);

        assertTrue(result);
    }

    @Test
    void shouldDivideTwoNumbers() {
        int result = Calculator.divide(10, 2);

        assertEquals(5, result);
    }

    @Test
    void shouldDivideIntegersWithoutDecimalPart() {
        int result = Calculator.divide(7, 2);

        assertEquals(3, result);
    }

    @Test
    void shouldThrowExceptionWhenDividingByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Calculator.divide(10, 0)
        );

        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}
