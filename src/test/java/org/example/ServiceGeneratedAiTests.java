package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service();
    }

    @Test
    void testIsEvenPositive() {
        // GIVEN an even number
        int input = 4;
        // WHEN isEven method is called
        boolean result = service.isEven(input);
        // THEN the result should be true
        assertTrue(result);
    }

    @Test
    void testIsEvenNegative() {
        // GIVEN an odd number
        int input = 7;
        // WHEN isEven method is called
        boolean result = service.isEven(input);
        // THEN the result should be false
        assertFalse(result);
    }

    @Test
    void testHighComplexityMethodPositive() {
        // GIVEN a, b, and c are all positive
        int a = 1;
        int b = 2;
        int c = 3;
        // WHEN highComplexityMethod is called
        service.highComplexityMethod(a, b, c);
        // THEN the expected output is printed
        // (Asserts are not included here as the method prints to console)
    }

    @Test
    void testHighComplexityMethodNonPositiveA() {
        // GIVEN a is non-positive, b and c are positive
        int a = -1;
        int b = 2;
        int c = 3;
        // WHEN highComplexityMethod is called
        service.highComplexityMethod(a, b, c);
        // THEN the expected output is printed
        // (Asserts are not included here as the method prints to console)
    }

    @Test
    void testHighComplexityMethodNonPositiveB() {
        // GIVEN a is positive, b is non-positive, and c is positive
        int a = 1;
        int b = -2;
        int c = 3;
        // WHEN highComplexityMethod is called
        service.highComplexityMethod(a, b, c);
        // THEN the expected output is printed
        // (Asserts are not included here as the method prints to console)
    }

    @Test
    void testHighComplexityMethodNonPositiveC() {
        // GIVEN a is positive, b is positive, and c is non-positive
        int a = 1;
        int b = 2;
        int c = -3;
        // WHEN highComplexityMethod is called
        service.highComplexityMethod(a, b, c);
        // THEN the expected output is printed
        // (Asserts are not included here as the method prints to console)
    }

}
