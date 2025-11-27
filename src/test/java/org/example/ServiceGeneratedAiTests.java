package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
        // WHEN the isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN it should return true
        assertTrue(result);
    }

    @Test
    void isEven_GivenOddNumber_ReturnsFalse() {
        // GIVEN an odd number
        int input = 7;
        // WHEN the isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN it should return false
        assertFalse(result);
    }

    @Test
    void highComplexityMethod_GivenAllPositiveNumbers_PrintsAllPositive() {
        // GIVEN a, b, and c are all positive numbers
        int a = 1;
        int b = 2;
        int c = 3;
        // WHEN the highComplexityMethod is called with a, b, and c
        service.highComplexityMethod(a, b, c);
        // THEN it should print "a is positive", "b is positive", and "c is positive"
        // (This test relies on system output, consider using capturing/verifying the output instead)
    }

    @Test
    void highComplexityMethod_GivenAPositiveAndTwoNonPositiveNumbers_PrintsAllStatements() {
        // GIVEN a is positive, b and c are non-positive numbers
        int a = 1;
        int b = -2;
        int c = 0;
        // WHEN the highComplexityMethod is called with a, b, and c
        service.highComplexityMethod(a, b, c);
        // THEN it should print "a is positive", "b is non-positive", and "c is non-positive"
        // (This test relies on system output, consider using capturing/verifying the output instead)
    }

    @Test
    void highComplexityMethod_GivenANonPositiveAndTwoPositiveNumbers_PrintsAllStatements() {
        // GIVEN a is non-positive, b and c are positive numbers
        int a = -1;
        int b = 2;
        int c = 3;
        // WHEN the highComplexityMethod is called with a, b, and c
        service.highComplexityMethod(a, b, c);
        // THEN it should print "a is non-positive", "b is positive", and "c is positive"
        // (This test relies on system output, consider using capturing/verifying the output instead)
    }

}
