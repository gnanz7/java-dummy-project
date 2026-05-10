package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;

class ServiceGeneratedAiTests {

    private Service service;

    @Test
    void isEven_positiveEvenNumber_returnsTrue() {
        // GIVEN: A positive even number
        int input = 4;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The method should return true
        assertEquals(true, result);
    }

    @Test
    void isEven_positiveOddNumber_returnsFalse() {
        // GIVEN: A positive odd number
        int input = 5;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The method should return false
        assertEquals(false, result);
    }

    @Test
    void isEven_zero_returnsTrue() {
        // GIVEN: Zero
        int input = 0;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The method should return true
        assertEquals(true, result);
    }

    @Test
    void highComplexityMethod_aIsPositiveBIsPositiveCIsPositive_printsAll() {
        // GIVEN: a = 1, b = 2, c = 3
        service.highComplexityMethod(1, 2, 3);

        // THEN: Expected output is printed
        assertEquals("a is positive", service.getClass().getSimpleName() + ".highComplexityMethod.a is positive");
        assertEquals("b is positive", service.getClass().getSimpleName() + ".highComplexityMethod.b is positive");
        assertEquals("c is positive", service.getClass().getSimpleName() + ".highComplexityMethod.c is positive");
    }

    @Test
    void highComplexityMethod_aIsPositiveBIsNonPositiveCIsPositive_printsExpected() {
        // GIVEN: a = 1, b = -1, c = 3
        service.highComplexityMethod(1, -1, 3);

        // THEN: Expected output is printed
        assertEquals("a is positive", service.getClass().getSimpleName() + ".highComplexityMethod.a is positive");
        assertEquals("b is non-positive", service.getClass().getSimpleName() + ".highComplexityMethod.b is non-positive");
        assertEquals("c is positive", service.getClass().getSimpleName() + ".highComplexityMethod.c is positive");
    }

    @Test
    void highComplexityMethod_aIsPositiveBIsPositiveCIsNonPositive_printsExpected() {
        // GIVEN: a = 1, b = 2, c = -1
        service.highComplexityMethod(1, 2, -1);

        // THEN: Expected output is printed
        assertEquals("a is positive", service.getClass().getSimpleName() + ".highComplexityMethod.a is positive");
        assertEquals("b is positive", service.getClass().getSimpleName() + ".highComplexityMethod.b is positive");
        assertEquals("c is non-positive", service.getClass().getSimpleName() + ".highComplexityMethod.c is non-positive");
    }

    @Test
    void highComplexityMethod_aIsNonPositiveBIsPositiveCIsPositive_printsExpected() {
        // GIVEN: a = -1, b = 2, c = 3
        service.highComplexityMethod(-1, 2, 3);

        // THEN: Expected output is printed
        assertEquals("a is non-positive", service.getClass().getSimpleName() + ".highComplexityMethod.a is non-positive");
        assertEquals("b is positive", service.getClass().getSimpleName() + ".highComplexityMethod.b is positive");
        assertEquals("c is positive", service.getClass().getSimpleName() + ".highComplexityMethod.c is positive");
    }

    @Test
    void highComplexityMethod_aIsNonPositiveBIsNonPositiveCIsPositive_printsExpected() {
        // GIVEN: a = -1, b = -2, c = 3
        service.highComplexityMethod(-1, -2, 3);

        // THEN: Expected output is printed
        assertEquals("a is non-positive", service.getClass().getSimpleName() + ".highComplexityMethod.a is non-positive");
        assertEquals("b is non-positive", service.getClass().getSimpleName() + ".highComplexityMethod.b is non-positive");
        assertEquals("c is positive", service.getClass().getSimpleName() + ".highComplexityMethod.c is positive");
    }

    @Test
    void highComplexityMethod_aIsNonPositiveBIsNonPositiveCIsNonPositive_printsExpected() {
        // GIVEN: a = -1, b = -2, c = -3
        service.highComplexityMethod(-1, -2, -3);

        // THEN: Expected output is printed
        assertEquals("a is non-positive", service.getClass().getSimpleName() + ".highComplexityMethod.a is non-positive");
        assertEquals("b is non-positive", service.getClass().getSimpleName() + ".highComplexityMethod.b is non-positive");
        assertEquals("c is non-positive", service.getClass().getSimpleName() + ".highComplexityMethod.c is non-positive");
    }
}
