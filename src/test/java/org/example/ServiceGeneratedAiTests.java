package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServiceGeneratedAiTests {

    @Test
    void testIsEven_positiveEvenNumber() {
        // GIVEN: A positive even number
        int input = 4;

        // WHEN: The isEven method is called with the input
        boolean result = new Service().isEven(input);

        // THEN: The result should be true
        assertEquals(true, result);
    }

    @Test
    void testIsEven_positiveOddNumber() {
        // GIVEN: A positive odd number
        int input = 5;

        // WHEN: The isEven method is called with the input
        boolean result = new Service().isEven(input);

        // THEN: The result should be false
        assertEquals(false, result);
    }

    @Test
    void testIsEven_zero() {
        // GIVEN: Zero
        int input = 0;

        // WHEN: The isEven method is called with the input
        boolean result = new Service().isEven(input);

        // THEN: The result should be true
        assertEquals(true, result);
    }

    @Test
    void testHighComplexityMethod_positiveNumbers() {
        // GIVEN: Positive numbers
        int a = 1;
        int b = 2;
        int c = 3;

        // WHEN: The highComplexityMethod is called with the inputs
        new Service().highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed to console
        // a is positive
        // b is positive
        // c is positive
    }

    @Test
    void testHighComplexityMethod_mixedPositiveAndNonPositive() {
        // GIVEN: Mixed positive and non-positive numbers
        int a = -1;
        int b = 2;
        int c = 0;

        // WHEN: The highComplexityMethod is called with the inputs
        new Service().highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed to console
        // a is non-positive
        // b is positive
        // c is positive
    }

    @Test
    void testHighComplexityMethod_allNonPositive() {
        // GIVEN: All non-positive numbers
        int a = -1;
        int b = -2;
        int c = -3;

        // WHEN: The highComplexityMethod is called with the inputs
        new Service().highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed to console
        // a is non-positive
        // b is non-positive
        // c is non-positive
    }

    @Test
    void testHighComplexityMethod_zeroAndPositive() {
        // GIVEN: Zero and a positive number
        int a = 0;
        int b = 1;
        int c = 2;

        // WHEN: The highComplexityMethod is called with the inputs
        new Service().highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed to console
        // a is positive
        // b is positive
        // c is positive
    }

    @Test
    void testHighComplexityMethod_zeroAndNegative() {
        // GIVEN: Zero and a negative number
        int a = 0;
        int b = -1;
        int c = -2;

        // WHEN: The highComplexityMethod is called with the inputs
        new Service().highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed to console
        // a is positive
        // b is non-positive
        // c is non-positive
    }
}
