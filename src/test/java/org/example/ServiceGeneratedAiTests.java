package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;

import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api엮BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    void setUp() {
        service = Mockito.mock(Service.class);
    }

    @Test
    void isEven_positiveEvenNumber_returnsTrue() {
        // GIVEN: A positive even number
        int input = 4;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The result should be true
        assertTrue(result);
    }

    @Test
    void isEven_positiveOddNumber_returnsFalse() {
        // GIVEN: A positive odd number
        int input = 5;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The result should be false
        assertFalse(result);
    }

    @Test
    void isEven_zero_returnsTrue() {
        // GIVEN: Zero
        int input = 0;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The result should be true
        assertTrue(result);
    }

    @Test
    void highComplexityMethod_aIsPositiveBPositiveCPositive_printsAll() {
        // GIVEN: a is positive, b is positive, and c is positive
        int a = 1;
        int b = 2;
        int c = 3;

        // WHEN: The highComplexityMethod is called with a, b, and c
        String output = service.highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed
        assertEquals("a is positive\nb is positive\nc is positive", output);
    }

    @Test
    void highComplexityMethod_aIsPositiveBPositiveCNonPositive_printsAll() {
        // GIVEN: a is positive, b is positive, and c is non-positive
        int a = 1;
        int b = 2;
        int c = 0;

        // WHEN: The highComplexityMethod is called with a, b, and c
        String output = service.highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed
        assertEquals("a is positive\nb is positive\nc is non-positive", output);
    }

    @Test
    void highComplexityMethod_aIsPositiveBNonPositiveCPositive_printsAll() {
        // GIVEN: a is positive, b is non-positive, and c is positive
        int a = 1;
        int b = 0;
        int c = 3;

        // WHEN: The highComplexityMethod is called with a, b, and c
        String output = service.highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed
        assertEquals("a is positive\nb is non-positive\nc is positive", output);
    }

    @Test
    void highComplexityMethod_aIsPositiveBNonPositiveCNonPositive_printsAll() {
        // GIVEN: a is positive, b is non-positive, and c is non-positive
        int a = 1;
        int b = 0;
        int c = 0;

        // WHEN: The highComplexityMethod is called with a, b, and c
        String output = service.highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed
        assertEquals("a is positive\nb is non-positive\nc is non-positive", output);
    }

    @Test
    void highComplexityMethod_aIsNonPositiveBPositiveCPositive_printsAll() {
        // GIVEN: a is non-positive, b is positive, and c is positive
        int a = 0;
        int b = 2;
        int c = 3;

        // WHEN: The highComplexityMethod is called with a, b, and c
        String output = service.highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed
        assertEquals("a is non-positive\nb is positive\nc is positive", output);
    }

    @Test
    void highComplexityMethod_aIsNonPositiveBPositiveCNonPositive_printsAll() {
        // GIVEN: a is non-positive, b is positive, and c is non-positive
        int a = 0;
        int b = 2;
        int c = 0;

        // WHEN: The highComplexityMethod is called with a, b, and c
        String output = service.highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed
        assertEquals("a is non-positive\nb is positive\nc is non-positive", output);
    }

    @Test
    void highComplexityMethod_aIsNonPositiveBNonPositiveCNonPositive_printsAll() {
        // GIVEN: a is non-positive, b is non-positive, and c is non-positive
        int a = 0;
        int b = 0;
        int c = 0;

        // WHEN: The highComplexityMethod is called with a, b, and c
        String output = service.highComplexityMethod(a, b, c);

        // THEN: Expected output should be printed
        assertEquals("a is non-positive\nb is non-positive\nc is non-positive", output);
    }
}
