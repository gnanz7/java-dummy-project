package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClientGeneratedAiTests {

    private Client client;

    @BeforeEach
    public void setUp() {
        client = new Client(); // Assuming Client has a no-arg constructor
    }

    @Test
    public void testGreeting() {
        String result = client.greeting("John");
        assertEquals("Hello, John!", result);
    }

    @Test
    public void testGreetingWithNullName() {
        String result = client.greeting(null);
        assertEquals("Hello, null!", result);
    }

    @Test
    public void testGreetingWithEmptyName() {
        String result = client.greeting("");
        assertEquals("Hello, !", result);
    }
}
