package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;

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
    void testIsEven_PositiveNumber() {
        // GIVEN: A positive integer
        int number = 4;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(number);
        // THEN: The result should be true
        assertEquals(true, result);
    }

    @Test
    void testIsEven_NegativeNumber() {
        // GIVEN: A negative integer
        int number = -6;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(number);
        // THEN: The result should be true
        assertEquals(true, result);
    }

    @Test
    void testIsEven_Zero() {
        // GIVEN: Zero
        int number = 0;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(number);
        // THEN: The result should be true
        assertEquals(true, result);
    }

    @Test
    void testIsEven_OddNumber() {
        // GIVEN: An odd integer
        int number = 7;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(number);
        // THEN: The result should be false
        assertEquals(false, result);
    }

    @Test
    void testHighComplexityMethod_AllPositive() {
        // GIVEN: Three positive integers
        int a = 1;
        int b = 2;
        int c = 3;
        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN: The expected output should be printed to the console (not tested here) - This test relies on printing to the console which is not directly testable using assertions. Consider refactoring the method for easier testing or using a mocking framework to control its behavior. 
    }

    @Test
    void testHighComplexityMethod_OneNegative() {
        // GIVEN: One negative integer and two positive integers
        int a = -1;
        int b = 2;
        int c = 3;
        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN: The expected output should be printed to the console (not tested here) - Similar to the previous test, consider refactoring or mocking for better testability. 
    }

    @Test
    void testHighComplexityMethod_TwoNegative() {
        // GIVEN: Two negative integers and one positive integer
        int a = -1;
        int b = -2;
        int c = 3;
        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN: The expected output should be printed to the console (not tested here) - Again, consider refactoring or mocking for easier testing. 
    }

    @Test
    void testHighComplexityMethod_AllNegative() {
        // GIVEN: Three negative integers
        int a = -1;
        int b = -2;
        int c = -3;
        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN: The expected output should be printed to the console (not tested here) - Same as before, consider refactoring or mocking for better testability. 
    }

}
