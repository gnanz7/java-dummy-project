package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.assertj.core.api.Assertions.assertThat;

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
    public void testIsEven_positiveEvenNumber() {
        // GIVEN: A positive even number
        int input = 4;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The result should be true
        assertThat(result).isTrue();
    }

    @Test
    public void testIsEven_positiveOddNumber() {
        // GIVEN: A positive odd number
        int input = 5;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The result should be false
        assertThat(result).isFalse();
    }

    @Test
    public void testIsEven_zero() {
        // GIVEN: Zero
        int input = 0;

        // WHEN: The isEven method is called with the input
        boolean result = service.isEven(input);

        // THEN: The result should be true
        assertThat(result).isTrue();
    }

    @Test
    public void testHighComplexityMethod_positiveNumbers() {
        // GIVEN: Positive numbers
        int a = 1;
        int b = 2;
        int c = 3;

        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);

        // THEN: Expected output
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("a is positive");
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("b is positive");
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("c is positive");
    }

    @Test
    public void testHighComplexityMethod_mixedPositiveAndNonPositive() {
        // GIVEN: Mixed positive and non-positive numbers
        int a = -1;
        int b = 2;
        int c = 0;

        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);

        // THEN: Expected output
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("a is non-positive");
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("b is positive");
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("c is positive");
    }

    @Test
    public void testHighComplexityMethod_allNonPositive() {
        // GIVEN: All non-positive numbers
        int a = -1;
        int b = 0;
        int c = -2;

        // WHEN: The highComplexityMethod is called with the inputs
        service.highComplexityMethod(a, b, c);

        // THEN: Expected output
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("a is non-positive");
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("b is non-positive");
        assertThat(System.out.println(service.highComplexityMethod(a, b, c))).contains("c is non-positive");
    }
}

// Custom annotation to ensure the tests are executed
class MyAnnotations {
    @ExtendWith(MyCustomExtension.class)
    public @interface CustomAnnotation {}
}

class MyCustomExtension implements org.junit.jupiter.api.extension.ExtensionContext.TestRunnerFactory {
    @Override
    public org.junit.jupiter.api.extension.TestContextRunner createTestContextRunner(org.junit.jupiter.api.TestContext context) throws Exception {
        return new MyTestContextRunner(context);
    }
}

class MyTestContextRunner extends org.junit.jupiter.api.extension.TestContextRunner {
}
