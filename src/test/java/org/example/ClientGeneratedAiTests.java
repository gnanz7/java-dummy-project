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
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ClientGeneratedAiTests {

    private Client client;
    @Mock
    private Service service;

    @BeforeEach
    void setUp() {
        client = new Client(service);
    }

    @Test
    void greeting_validName_returnsCorrectGreeting() {
        // GIVEN: Setup the mock service to return a negative result for isEven
        when(service.isEven(1)).thenReturn(false);

        // WHEN: Call the greeting method with a valid name
        String result = client.greeting("John");

        // THEN: Assert that the greeting method returns the expected greeting
        Assertions.assertThat(result).isEqualTo("Hello, John");
    }

    @Test
    void greeting_invalidName_throwsIllegalArgumentException() {
        // GIVEN: Setup the mock service to return a negative result for isEven
        when(service.isEven(1)).thenReturn(false);

        // WHEN: Call the greeting method with a null name
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> client.greeting(null));

        // WHEN: Call the greeting method with an empty string
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> client.greeting(""));
    }

    @Test
    void greeting_evenLengthName_returnsUppercaseGreeting() {
        // GIVEN: Setup the mock service to return a positive result for isEven
        when(service.isEven(10)).thenReturn(true);

        // WHEN: Call the greeting method with a valid name
        String result = client.greeting("John");

        // THEN: Assert that the greeting method returns the expected greeting
        Assertions.assertThat(result).isEqualTo("Hello, JOHN");
    }

    @Test
    void greeting_oddLengthName_returnsLowercaseGreeting() {
        // GIVEN: Setup the mock service to return a negative result for isEven
        when(service.isEven(10)).thenReturn(false);

        // WHEN: Call the greeting method with a valid name
        String result = client.greeting("John");

        // THEN: Assert that the greeting method returns the expected greeting
        Assertions.assertThat(result).isEqualTo("Hello, John");
    }
}
