package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service();
    }

    @Test
    @DisplayName("isEven method - positive even number")
    void isEvenPositiveEven() {
        // GIVEN: Input is a positive even number
        int input = 4;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The result should be true
        assertEquals(true, result);
    }

    @Test
    @DisplayName("isEven method - positive odd number")
    void isEvenPositiveOdd() {
        // GIVEN: Input is a positive odd number
        int input = 5;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The result should be false
        assertEquals(false, result);
    }

    @Test
    @DisplayName("isEven method - zero")
    void isEvenZero() {
        // GIVEN: Input is zero
        int input = 0;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The result should be true
        assertEquals(true, result);
    }

    @Test
    @DisplayName("highComplexityMethod - a = 0, b = 0, c = 0")
    void highComplexityMethodZeroZeroZero() {
        // GIVEN: a = 0, b = 0, c = 0
        int a = 0;
        int b = 0;
        int c = 0;
        // WHEN: The highComplexityMethod is called with a, b, and c
        service.highComplexityMethod(a, b, c);
        // THEN: Expected output should be printed to console
        // a is positive
        // b is positive
        // c is positive
    }

    @Test
    @DisplayName("highComplexityMethod - a = 1, b = 1, c = 1")
    void highComplexityMethodPositivePositivePositive() {
        // GIVEN: a = 1, b = 1, c = 1
        int a = 1;
        int b = 1;
        int c = 1;
        // WHEN: The highComplexityMethod is called with a, b, and c
        service.highComplexityMethod(a, b, c);
        // THEN: Expected output should be printed to console
        // a is non-positive
        // b is positive
        // c is positive
    }

    @Test
    @DisplayName("highComplexityMethod - a = -1, b = -1, c = -1")
    void highComplexityMethodNegativeNegativeNegative() {
        // GIVEN: a = -1, b = -1, c = -1
        int a = -1;
        int b = -1;
        int c = -1;
        // WHEN: The highComplexityMethod is called with a, b, and c
        service.highComplexityMethod(a, b, c);
        // THEN: Expected output should be printed to console
        // a is non-positive
        // b is non-positive
        // c is non-positive
    }

    @Test
    @DisplayName("highComplexityMethod - a = 1, b = 0, c = 1")
    void highComplexityMethodPositiveZeroPositive() {
        // GIVEN: a = 1, b = 0, c = 1
        int a = 1;
        int b = 0;
        int c = 1;
        // WHEN: The highComplexityMethod is called with a, b, and c
        service.highComplexityMethod(a, b, c);
        // THEN: Expected output should be printed to console
        // a is non-positive
        // b is non-positive
        // c is positive
    }
}
