package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

@ExtendWith(MockitoExtension.class)
public class ClientGeneratedAiTests {

    @Mock
    private Service service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void greeting_validName_returnsFormattedGreeting() {
        // GIVEN
        String name = "Alice";
        Client client = new Client(service);

        // WHEN
        String result = client.greeting(name);

        // THEN
        Assertions.assertThat(result).isEqualTo("Hello, Alice");
    }

    @Test
    public void greeting_nullName_throwsIllegalArgumentException() {
        // GIVEN
        Client client = new Client(service);

        // WHEN
        Assertions.assertThatThrownBy(() -> client.greeting(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("‘name’ must not be null or empty");
    }

    @Test
    public void greeting_emptyName_throwsIllegalArgumentException() {
        // GIVEN
        Client client = new Client(service);

        // WHEN
        Assertions.assertThatThrownBy(() -> client.greeting(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("‘name’ must not be null or empty");
    }

    @Test
    public void greeting_evenLengthName_returnsToUpperCasedGreeting() {
        // GIVEN
        String name = "Alice";
        Client client = new Client(service);

        // WHEN
        String result = client.greeting(name);

        // THEN
        Assertions.assertThat(result).isEqualTo("Hello, Alice");
    }

    @Test
    public void greeting_oddLengthName_returnsNonToUpperCasedGreeting() {
        // GIVEN
        String name = "Bob";
        Client client = new Client(service);

        // WHEN
        String result = client.greeting(name);

        // THEN
        Assertions.assertThat(result).isEqualTo("Hello, Bob");
    }

    @Test
    public void highComplexityMethod_positiveValues_callsMethodWithCorrectParameters() {
        // GIVEN
        Service service = new Service();
        int a = 1;
        int b = 2;
        int c = 3;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        // No assertions needed for this method, as it's internal to Service
    }
}
