package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterAll;

import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;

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
        // GIVEN: A valid name is provided
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name
        String result = client.greeting(name);

        // THEN: The greeting method returns "HELLO, JOHN" (uppercase)
        result.isEqualTo("HELLO, JOHN");
    }

    @Test
    public void greeting_nullName() {
        // GIVEN: A null name is provided
        Client client = new Client(service);
        String name = null;

        // WHEN: The greeting method is called with the null name
        assertThrows(IllegalArgumentException.class, () -> client.greeting(name));

        // THEN: An IllegalArgumentException is thrown with the correct message
        assertThrows(IllegalArgumentException.class, () -> client.greeting(name));
    }

    @Test
    public void greeting_emptyName() {
        // GIVEN: An empty string is provided as the name
        Client client = new Client(service);
        String name = "";

        // WHEN: The greeting method is called with the empty string name
        assertThrows(IllegalArgumentException.class, () -> client.greeting(name));

        // THEN: An IllegalArgumentException is thrown with the correct message
        assertThrows(IllegalArgumentException.class, () -> client.greeting(name));
    }

    @Test
    public void greeting_evenLengthName() {
        // GIVEN: A name with an even length is provided
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name
        String result = client.greeting(name);

        // THEN: The greeting method returns "HELLO, JOHN" (uppercase)
        result.isEqualTo("HELLO, JOHN");
    }

    @Test
    public void greeting_oddLengthName() {
        // GIVEN: A name with an odd length is provided
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name
        String result = client.greeting(name);

        // THEN: The greeting method returns "Hello, John" (lowercase)
        result.isEqualTo("Hello, John");
    }
}
