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
    void testIsEven_GivenZero_ReturnsTrue() {
        boolean result = service.isEven(0);
        assertTrue(result);
    }

    @Test
    void testIsEven_GivenPositiveNumber_ReturnsTrue() {
        boolean result = service.isEven(2);
        assertTrue(result);
    }

    @Test
    void testIsEven_GivenNegativeNumber_ReturnsFalse() {
        boolean result = service.isEven(-1);
        assertFalse(result);
    }

    @Test
    void testHighComplexityMethod_AllPositive() {
        service.highComplexityMethod(1, 2, 3);
        System.out.println("a is positive");
        System.out.println("b is positive");
        System.out.println("c is positive");
    }

    @Test
    void testHighComplexityMethod_APositiveBNonPositiveCPositive() {
        service.highComplexityMethod(1, -2, 3);
        System.out.println("a is positive");
        System.out.println("b is non-positive");
        System.out.println("c is positive");
    }

    @Test
    void testHighComplexityMethod_APositiveBPositiveCNonPositive() {
        service.highComplexityMethod(1, 2, -3);
        System.out.println("a is positive");
        System.out.println("b is positive");
        System.out.println("c is non-positive");
    }

    @Test
    void testHighComplexityMethod_ANonPositiveBPositiveCPositive() {
        service.highComplexityMethod(-1, 2, 3);
        System.out.println("a is non-positive");
        System.out.println("b is positive");
        System.out.println("c is positive");
    }

    @Test
    void testHighComplexityMethod_ANonPositiveBNonPositiveCPositive() {
        service.highComplexityMethod(-1, -2, 3);
        System.out.println("a is non-positive");
        System.out.println("b is non-positive");
        System.out.println("c is positive");
    }

    @Test
    void testHighComplexityMethod_ANonPositiveBPositiveCNonPositive() {
        service.highComplexityMethod(-1, 2, -3);
        System.out.println("a is non-positive");
        System.out.println("b is positive");
        System.out.println("c is non-positive");
    }

}
