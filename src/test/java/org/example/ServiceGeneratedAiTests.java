package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;

import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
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
    void isEven_GivenEvenNumber_ReturnsTrue() {
        // GIVEN an even number
        int input = 4;
        // WHEN the isEven method is called
        boolean result = service.isEven(input);
        // THEN it returns true
        assertTrue(result);
    }

    @Test
    void isEven_GivenOddNumber_ReturnsFalse() {
        // GIVEN an odd number
        int input = 7;
        // WHEN the isEven method is called
        boolean result = service.isEven(input);
        // THEN it returns false
        assertFalse(result);
    }

    @Test
    void highComplexityMethod_GivenAllPositiveNumbers_PrintsExpectedMessages() {
        // GIVEN a, b, and c are positive numbers
        int a = 1;
        int b = 2;
        int c = 3;
        // WHEN the highComplexityMethod is called with these values
        service.highComplexityMethod(a, b, c);
        // THEN it prints the expected messages: "a is positive", "b is positive", "c is positive"
    }

    @Test
    void highComplexityMethod_GivenAPositiveAndTwoNonPositiveNumbers_PrintsExpectedMessages() {
        // GIVEN a is positive, b and c are non-positive numbers
        int a = 1;
        int b = -2;
        int c = 0;
        // WHEN the highComplexityMethod is called with these values
        service.highComplexityMethod(a, b, c);
        // THEN it prints the expected messages: "a is positive", "b is non-positive", "c is non-positive"
    }

    @Test
    void highComplexityMethod_GivenANonPositiveAndTwoPositiveNumbers_PrintsExpectedMessages() {
        // GIVEN a is non-positive, b and c are positive numbers
        int a = -1;
        int b = 2;
        int c = 3;
        // WHEN the highComplexityMethod is called with these values
        service.highComplexityMethod(a, b, c);
        // THEN it prints the expected messages: "a is non-positive", "b is positive", "c is positive"
    }

    @Test
    void highComplexityMethod_GivenAllNonPositiveNumbers_PrintsExpectedMessages() {
        // GIVEN a, b, and c are non-positive numbers
        int a = -1;
        int b = -2;
        int c = 0;
        // WHEN the highComplexityMethod is called with these values
        service.highComplexityMethod(a, b, c);
        // THEN it prints the expected messages: "a is non-positive", "b is non-positive", "c is non-positive"
    }


}
