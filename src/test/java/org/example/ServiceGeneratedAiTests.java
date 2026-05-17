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
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;


class ServiceGeneratedAiTests {

    private Service service;

    @Test
    void isEven_positiveNumber_returnsTrue() {
        when(service.isEven(4)).thenReturn(true);
        assertTrue(service.isEven(4));
    }

    @Test
    void isEven_negativeNumber_returnsFalse() {
        when(service.isEven(-4)).thenReturn(false);
        assertFalse(service.isEven(-4));
    }

    @Test
    void highComplexityMethod_aIsZero_bIsPositive_cIsPositive() {
        when(service.isEven(0)).thenReturn(true);
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        assertEquals("a is positive", service.highComplexityMethod(0, 5, 10));
        assertEquals("b is positive", service.highComplexityMethod(0, 5, 10));
        assertEquals("c is positive", service.highComplexityMethod(0, 5, 10));
    }

    @Test
    void highComplexityMethod_aIsZero_bIsNegative_cIsPositive() {
        when(service.isEven(0)).thenReturn(true);
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        assertEquals("a is positive", service.highComplexityMethod(0, -5, 10));
        assertEquals("b is non-positive", service.highComplexityMethod(0, -5, 10));
        assertEquals("c is positive", service.highComplexityMethod(0, -5, 10));
    }

    @Test
    void highComplexityMethod_aIsZero_bIsPositive_cIsNegative() {
        when(service.isEven(0)).thenReturn(true);
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(-10)).thenReturn(true);
        assertEquals("a is positive", service.highComplexityMethod(0, 5, -10));
        assertEquals("b is positive", service.highComplexityMethod(0, 5, -10));
        assertEquals("c is non-positive", service.highComplexityMethod(0, 5, -10));
    }

    @Test
    void highComplexityMethod_aIsNegative_bIsPositive_cIsPositive() {
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        assertEquals("a is non-positive<unused447>", service.highComplexityMethod(-5, 5, 10));
        assertEquals("b is positive", service.highComplexityMethod(-5, 5, 10));
        assertEquals("c is positive", service.highComplexityMethod(-5, 5, 10));
    }

    @Test
    void highComplexityMethod_aIsNegative_bIsNegative_cIsPositive() {
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        assertEquals("a is non-positive", service.highComplexityMethod(-5, -5, 10));
        assertEquals("b is non-positive", service.highComplexityMethod(-5, -5, 10));
        assertEquals("c is positive", service.highComplexityMethod(-5, -5, 10));
    }

    @Test
    void highComplexityMethod_aIsNegative_bIsPositive_cIsNegative() {
        when(service.isEven(-5)).thenReturn(false);
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(-10)).thenReturn(true);
        assertEquals("a is non-positive", service.highComplexityMethod(-5, 5, -10));
        assertEquals("b is positive", service.highComplexityMethod(-5, 5, -10));
        assertEquals("c is non-positive", service.highComplexityMethod(-5, 5, -10));
    }

    @Test
    void highComplexityMethod_aIsPositive_bIsPositive_cIsPositive() {
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(5)).thenReturn(false);
        when(service.isEven(10)).thenReturn(true);
        assertEquals("a is positive", service.highComplexityMethod(5, 5, 10));
        assertEquals("b is positive", service.highComplexityMethod(5, 5, 10));
        assertEquals("c is positive", service.highComplexityMethod(5, 5, 10));
    }
}
