package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.mockito.Mock;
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
        GIVEN int input = 4;
        WHEN boolean result = service.isEven(input);
        THEN assertTrue(result);
    }

    @Test
    void testIsEvenNegative() {
        GIVEN int input = -5;
        WHEN boolean result = service.isEven(input);
        THEN assertFalse(result);
    }

    @Test
    void testHighComplexityMethodPositive() {
        GIVEN int a = 1, b = 2, c = 3;
        WHEN service.highComplexityMethod(a, b, c);
        THEN assertEquals(System.out.println("a is positive"), "a is positive");
        THEN assertEquals(System.out.println("b is positive"), "b is positive");
        THEN assertEquals(System.out.println("c is positive"), "c is positive");
    }

    @Test
    void testHighComplexityMethodNonPositiveA() {
        GIVEN int a = 0, b = -2, c = 3;
        WHEN service.highComplexityMethod(a, b, c);
        THEN assertEquals(System.out.println("a is positive"), "a is non-positive");
        THEN assertEquals(System.out.println("b is non-positive"), "b is non-positive");
        THEN assertEquals(System.out.println("c is positive"), "c is positive");
    }

    @Test
    void testHighComplexityMethodNegativeA() {
        GIVEN int a = -1, b = 2, c = -3;
        WHEN service.highComplexityMethod(a, b, c);
        THEN assertEquals(System.out.println("a is positive"), "a is non-positive");
        THEN assertEquals(System.out.println("b is positive"), "b is positive");
        THEN assertEquals(System.out.println("c is positive"), "c is non-positive");
    }

}
