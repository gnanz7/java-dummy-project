package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterAll;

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
        Mockito.doNothing().when(service.isEven(Mockito.anyInt())).thenReturn(true);
    }

    @Test
    public void greeting_validName() {
        // GIVEN: A valid name is provided
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name
        String result = client.greeting(name);

        // THEN: The greeting method returns "HELLO, JOHN"
        Assertions.assertThat(result).isEqualTo("HELLO, JOHN");
    }

    @Test
    public void greeting_nullName() {
        // GIVEN: A null name is provided
        Client client = new Client(service);
        String name = null;

        // WHEN: The greeting method is called with the null name
        Assertions.assertThatThrownBy(() -> client.greeting(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("must not be null or empty");
    }

    @Test
    public void greeting_emptyName() {
        // GIVEN: An empty string is provided as the name
        Client client = new Client(service);
        String name = "";

        // WHEN: The greeting method is called with the empty string
        Assertions.assertThatThrownBy(() -> client.greeting(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("must not be null or empty");
    }

    @Test
    public void greeting_oddLengthName() {
        // GIVEN: A name with an odd length is provided
        Client client = new Client(service);
        String name = "John";

        // WHEN: The greeting method is called with the name
        String result = client.greeting(name);

        // THEN: The greeting method returns "Hello, John"
        Assertions.assertThat(result).isEqualTo("Hello, John");
    }
}
