package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Objects;

@ExtendWith(MyTestFactory.class)
public class ServiceGeneratedAiTests {

    private Service service;
    private String serviceHighComplexityMethodOutput;

    @BeforeEach
    void setUp() {
        service = new Service();
        serviceHighComplexityMethodOutput = "";
    }

    @Test
    public void testIsEven_positiveEvenNumber() {
        // GIVEN: A positive even number
        int input = 4;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The result should be true
        Assertions.assertThat(result).isTrue();
    }

    @Test
    public void testIsEven_positiveOddNumber() {
        // GIVEN: A positive odd number
        int input = 5;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The result should be false
        Assertions.assertThat(result).isFalse();
    }

    @Test
    public void testIsEven_zero() {
        // GIVEN: Zero
        int input = 0;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The result should be true
        Assertions.assertThat(result).isTrue();
    }

    @Test
    public void testIsEven_negativeEvenNumber() {
        // GIVEN: A negative even number
        int input = -4;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The result should be true
        Assertions.assertThat(result).isTrue();
    }

    @Test
    public void testIsEven_negativeOddNumber() {
        // GIVEN: A negative odd number
        int input = -5;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The result should be false
        Assertions.assertThat(result).isFalse();
    }

    @Test
    public void testHighComplexityMethod_positiveNumbers() {
        // GIVEN: Three positive numbers
        int a = 1;
        int b = 2;
        int c = 3;
        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN: Expected output should be printed to console
        serviceHighComplexityMethodOutput = "a is positive";
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("a is positive");
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("b is positive");
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("c is positive");
    }

    @Test
    public void testHighComplexityMethod_zeroAndPositive() {
        // GIVEN: a = 0, b = 1, c = 2
        int a = 0;
        int b = 1;
        int c = 2;
        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN: Expected output should be printed to console
        serviceHighComplexityMethodOutput = "a is positive";
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("a is positive");
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("b is positive");
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("c is positive");
    }

    @Test
    public void testHighComplexityMethod_negativeNumbers() {
        // GIVEN: a = -1, b = -2, c = -3
        int a = -1;
        int b = -2;
        int c = -3;
        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN: Expected output should be printed to console
        serviceHighComplexityMethodOutput = "a is non-positive";
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("a is non-positive");
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("b is non-positive");
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("c is non-positive");
    }

    @Test
    public void testHighComplexityMethod_mixedNumbers() {
        // GIVEN: a = 1, b = -2, c = 3
        int a = 1;
        int b = -2;
        int c = 3;
        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);
        // THEN: Expected output should be printed to console
        serviceHighComplexityMethodOutput = "a is positive";
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("a is positive");
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("b is non-positive");
        Assertions.assertThat(serviceHighComplexityMethodOutput).isEqualTo("c is positive");
    }
}
