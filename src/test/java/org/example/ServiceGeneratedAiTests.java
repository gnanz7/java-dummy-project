package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Objects;

@ExtendWith(MyAnnotations.class)
public class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service();
    }

    @Test
    public void isEven_positiveNumber_returnsTrue() {
        // GIVEN: A positive integer
        int input = 4;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The method returns true
        Assertions.assertThat(result).isTrue();
    }

    @Test
    public void isEven_negativeNumber_returnsFalse() {
        // GIVEN: A negative integer
        int input = -4;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The method returns false
        Assertions.assertThat(result).isFalse();
    }

    @Test
    public void isEven_zero_returnsTrue() {
        // GIVEN: Zero
        int input = 0;
        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);
        // THEN: The method returns true
        Assertions.assertThat(result).isTrue();
    }

    @Test
    public void highComplexityMethod_positiveNumbers_returnsExpectedValues() {
        // GIVEN: Three positive integers
        int a = 1;
        int b = 2;
        int c = 3;
        // WHEN: The highComplexityMethod is called with these values
        service.highComplexityMethod(a, b, c);
        // THEN: The expected output is printed to the console
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("a is positive");
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("b is positive");
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("c is positive");
    }

    @Test
    public void highComplexityMethod_mixedPositiveAndNonPositive_returnsExpectedValues() {
        // GIVEN: Mixed positive and non-positive integers
        int a = -1;
        int b = 2;
        int c = 0;
        // WHEN: The highComplexityMethod is called with these values
        service.highComplexityMethod(a, b, c);
        // THEN: The expected output is printed to the console
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("a is non-positive");
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("b is positive");
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("c is positive");
    }

    @Test
    public void highComplexityMethod_allNonPositive_returnsExpectedValues() {
        // GIVEN: All non-positive integers
        int a = -1;
        int b = -2;
        int c = -3;
        // WHEN: The highComplexityMethod is called with these values
        service.highComplexityMethod(a, b, c);
        // THEN: The expected output is printed to the console
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("a is non-positive");
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("b is non-positive");
        Assertions.assertThat(Objects.requireNonNull(System.out.getLast()
                .toString())).isEqualTo("c is non-positive");
    }
}
