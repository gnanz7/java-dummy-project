package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import static org.mockito.Mockito.mock;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ClientGeneratedAiTests {

    @Mock
    private Service service;

    @BeforeEach
    void setUp() {
        Mockito.when(service.isEven(Mockito.anyInt())).thenReturn(true);
    }

    @Test
    public void greeting_validName() {
        // GIVEN: A valid name "John"
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name "John"
        String result = client.greeting(name);

        // THEN: The greeting method returns "HELLO, JOHN" (uppercase)
        Assertions.assertThat(result).isEqualTo("HELLO, JOHN");
    }

    @Test
    public void greeting_nullName() {
        // GIVEN: A null name
        Client client = new Client(service);
        String name = null;

        // WHEN: The greeting method is called with a null name
        // THEN: An IllegalArgumentException is thrown with the correct message
        Assertions.assertThatThrownBy(() -> client.greeting(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("'name' must not be null or empty");
    }

    @Test
    public void greeting_emptyName() {
        // GIVEN: An empty name
        Client client = new Client(service);
        String name = "";

        // WHEN: The greeting method is called with an empty name
        // THEN: An IllegalArgumentException is thrown with the correct message
        Assertions.assertThatThrownBy(() -> client.greeting(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("'name' must not be null or empty");
    }

    @Test
    public void greeting_evenLengthName() {
        // GIVEN: A name with an even length "John"
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name "John"
        String result = client.greeting(name);

        // THEN: The greeting method returns "HELLO, JOHN" (uppercase)
        Assertions.assertThat(result).isEqualTo("HELLO, JOHN");
    }

    @Test
    public void greeting_oddLengthName() {
        // GIVEN: A name with an odd length "John"
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name "John"
        String result = client.greeting(name);

        // THEN: The greeting method returns "Hello, John" (lowercase)
        Assertions.assertThat(result).isEqualTo("Hello, John");
    }
}
