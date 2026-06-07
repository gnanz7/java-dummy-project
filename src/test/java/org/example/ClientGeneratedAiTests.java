package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeAll;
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
        // GIVEN: A valid name is provided
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name
        String result = client.greeting(name);

        // THEN: The greeting method returns "HELLO, JOHN" (uppercase)
        Assertions.assertThat(result).isEqualTo("HELLO, JOHN");
    }

    @Test
    public void greeting_nullName() {
        // GIVEN: A null name is provided
        Client client = new Client(service);
        String name = null;

        // WHEN: The greeting method is called with the null name
        Exception exception = Assertions.assertRaisesException(IllegalArgumentException.class, () -> client.greeting(name));

        // THEN: An IllegalArgumentException is thrown with the expected message
        Assertions.assertThat(exception.getMessage()).isEqualTo("'name' must not be null or empty");
    }

    @Test
    public void greeting_emptyName() {
        // GIVEN: An empty string is provided as the name
        Client client = new Client(service);
        String name = "";

        // WHEN: The greeting method is called with the empty string name
        Exception exception = Assertions.assertRaisesException(IllegalArgumentException.class, () -> client.greeting(name));

        // THEN: An IllegalArgumentException is thrown with the expected message
        Assertions.assertThat(exception.getMessage()).isEqualTo("'name' must not be null or empty");
    }

    @Test
    public void greeting_evenLengthName() {
        // GIVEN: A name with an even length is provided
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name
        String result = client.greeting(name);

        // THEN: The greeting method returns "HELLO, JOHN" (uppercase)
        Assertions.assertThat(result).isEqualTo("HELLO, JOHN");
    }

    @Test
    public void greeting_oddLengthName() {
        // GIVEN: A name with an odd length is provided
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name
        String result = client.greeting(name);

        // THEN: The greeting method returns "Hello, John" (lowercase)
        Assertions.assertThat(result).isEqualTo("Hello, John");
    }
}
