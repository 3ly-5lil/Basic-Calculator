import org.ak.Calculator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    static Calculator calculator;

    @BeforeAll
    static void setUp() {
        calculator = new Calculator();
    }

    @Test
    void shouldThrowException() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(2, 0);
        });
    }

    @Nested
    @DisplayName("Addition Tests")
    class IntegerOperationTests {
        @Test
        void shouldAddTwoNumbers() {
            int result = calculator.add(4, 8);
            assertEquals(12, result);
        }


        @Test
        void shouldSubtractTwoNumbers() {
            int result = calculator.sub(5, 2);
            assertEquals(3, result);
        }

        @Test
        void shouldMultiplyTwoNumbers() {
            int result = calculator.multiply(5, 2);
            assertEquals(10, result);
        }

        @Test
        void shouldDivideTwoNumbers() {
            int result = calculator.divide(20, 2);
            assertEquals(10, result);
        }
    }

    @Nested
    @DisplayName("Addition Tests")
    class DoubleOperationTests {
        double a = 4;
        double b = 2;

        @Test
        void shouldAddTwoNumbers() {
            double result = calculator.add(a, b);
            assertEquals(6, result);
        }


        @Test
        void shouldSubtractTwoNumbers() {
            double result = calculator.sub(a, b);
            assertEquals(2, result);
        }

        @Test
        void shouldMultiplyTwoNumbers() {
            double result = calculator.multiply(a, b);
            assertEquals(8, result);
        }

        @Test
        void shouldDivideTwoNumbers() {
            double result = calculator.divide(a, b);
            assertEquals(2, result);
        }
    }
}
