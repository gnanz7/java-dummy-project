package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;

import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.mockito.Mockito;

```java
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
        boolean result鳶 = service.isEven(input);
        // THEN: The result should be true
        Assertions.assertThat(result鳶).isTrue();
    }

    @Test
    public void testIsEven_negativeOddNumber() {
        // GIVEN: A negative odd number
        int input = -5;
        // WHEN: The isEven method is called with the input
        boolean result鳶 = service.isEven(input);
        // THEN: The result should be false
        Assertions.assertThat(result鳶).isFalse();
    }
