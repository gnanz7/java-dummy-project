package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ServiceTests {
    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service();
    }

    @Test
    void testIsEven_GivenEvenNumber_ReturnsTrue() {
        // GIVEN an even number
        int input = 4;
        // WHEN isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN the result should be true
        assertEquals(true, result);
    }

    @Test
    void testIsEven_GivenOddNumber_ReturnsFalse() {
        // GIVEN an odd number
        int input = 5;
        // WHEN isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN the result should be false
        assertEquals(false, result);
    }

    @Test
    void testHighComplexityMethod_GivenAllPositive() {
        // GIVEN a, b, and c are all positive
        int a = 1;
        int b = 2;
        int c = 3;
        // WHEN highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN the output should indicate that a, b, and c are all positive
    }

    @Test
    void testHighComplexityMethod_GivenAPositiveAndOthersNonPositive() {
        // GIVEN a is positive, b and c are non-positive
        int a = 1;
        int b = -2;
        int c = 0;
        // WHEN highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN the output should indicate that a is positive and b and c are non-positive
    }

}
