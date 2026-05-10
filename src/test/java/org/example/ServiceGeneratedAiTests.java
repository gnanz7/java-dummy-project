package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mockito;

@ExtendWith(MyAnnotations.class)
class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    void setUp() {
        service = Mockito.mock(Service.class);
    }

    @Test
    void isEven_positiveNumber_returnsTrue() {
        // GIVEN: A positive integer
        int input = 4;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The method should return true
        assertTrue(result);
    }

    @Test
    void isEven_negativeNumber_returnsFalse() {
        // GIVEN: A negative integer
        int input = -4;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The method should return false
        assertFalse(result);
    }

    @Test
    void highComplexityMethod_aIsZero_bIsPositive_cIsPositive() {
        // GIVEN: a = 0, b = 5, c = 10
        when(service.isEven(0)).thenReturn(true);
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);

        // WHEN: highComplexityMethod is called with a = 0, b = 5, c = 10
        service.highComplexityMethod(0, 5, 10);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsZero_bIsNegative_cIsPositive() {
        // GIVEN: a = 0, b = -5, c = 10
        when(service.isEven(0)).thenReturn(true);
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);

        // WHEN: highComplexityMethod is called with a = 0, b = -5, c = 10
        service.highComplexityMethod(0, -5, 10);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsZero_bIsPositive_cIsNegative() {
        // GIVEN: a = 0, b = 5,<unused1035> -10
        when(service.isEven(0)).thenReturn(true);
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(-10)).thenReturn(true);

        // WHEN: highComplexityMethod is called with a = 0, b = 5, c = -10
        service.highComplexityMethod(0, 5, -10);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsZero_bIsNegative_cIsNegative() {
        // GIVEN: a = 0, b = -5, c = -10
        when(service.isEven(0)).thenReturn(true);
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(-10)).thenReturn(true);

        // WHEN: highComplexityMethod is called with a = 0, b = -5, c = -10
        service.highComplexityMethod(0, -5, -10);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsPositive_bIsPositive_cIsPositive() {
        // GIVEN: a = 5, b = 10, c = 15
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        when(service.isEven(15)).thenReturn(false);

        // WHEN: highComplexityMethod is called with a = 5, b = 10, c = 15
        service.highComplexityMethod(5, 10, 15);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsNegative_bIsPositive_cIsPositive() {
        // GIVEN: a = -5, b = 10, c = 15
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        when(service.isEven(15)).thenReturn(false);

        // WHEN: highComplexityMethod is called with a = -5, b = 10, c = 15
        service.highComplexityMethod(-5, 10, 15);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsPositive_bIsNegative_cIsPositive() {
        // GIVEN: a = 5, b = -10, c = 15
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(-10)).thenReturn(true);
        when(service.isEven(15)).thenReturn(false);

        // WHEN: highComplexityMethod is called with a = 5, b = -10, c = 15
        service.highComplexityMethod(5, -10, 15);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsNegative_bIsNegative_cIsPositive() {
        // GIVEN: a = -5, b = -10, c = 15
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(-10)).thenReturn(true);
        when(service.isEven(15)).thenReturn(false);

        // WHEN: highComplexityMethod is called with a = -5, b = -10, c = 15
        service.highComplexityMethod(-5, -10, 15);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsPositive_bIsPositive_cIsNegative() {
        // GIVEN: a = 5, b = 10, c = -15
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        when(service.isEven(-15)).thenReturn(false);

        // WHEN: highComplexityMethod is called with a = 5, b = 10, c = -15
        service.highComplexityMethod(5, 10, -15);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsNegative_bIsPositive_cIsNegative() {
        // GIVEN: a = -5, b = 10, c = -15
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        when(service.isEven(-15)).thenReturn(false);

        // WHEN: highComplexityMethod is called with a = -5, b = 10, c = -15
        service.highComplexityMethod(-5, 10, -15);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsPositive_bIsNegative_cIsNegative() {
        // GIVEN: a = 5, b = -10, c = -15
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(-10)).thenReturn(true);
        when(service.isEven(-15)).thenReturn(false);

        // WHEN: highComplexityMethod is called with a = 5, b = -10, c = -15
        service.highComplexityMethod(5, -10, -15);
        // THEN: Expected output is printed
    }

    @Test
    void highComplexityMethod_aIsNegative_bIsNegative_cIsNegative() {
        // GIVEN: a = -5, b = -10, c = -15
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(-10)).thenReturn(true);
        when(service.isEven(-15)).thenReturn(false);

        // WHEN: highComplexityMethod is called with a = -5, b = -10, c = -15
        service.highComplexityMethod(-5, -10, -15);
        // THEN: Expected output is printed
    }
}
