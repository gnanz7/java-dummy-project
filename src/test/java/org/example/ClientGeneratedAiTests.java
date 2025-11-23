package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeAll;

import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class ClientGeneratedAiTests {

    private Service serviceMock;
    private Client client;

    @BeforeEach
    void setUp() {
        serviceMock = Mockito.mock(Service.class);
        client = new Client(serviceMock);
    }

    @Test
    void testGreetingWithEvenLengthName() {
        // GIVEN
        Mockito.when(serviceMock.isEven(4)).thenReturn(true);

        // WHEN
        String greeting = client.greeting("test");

        // THEN
        assertEquals("HELLO, TEST", greeting);
    }

    @Test
    void testGreetingWithOddLengthName() {
        // GIVEN
        Mockito.when(serviceMock.isEven(5)).thenReturn(false);

        // WHEN
        String greeting = client.greeting("test");

        // THEN
        assertEquals("Hello, test", greeting);
    }

    @Test
    void testGreetingWithNullName() {
        // GIVEN
        Mockito.when(serviceMock.isEven(-1)).thenReturn(false);

        // WHEN
        assertThrows(IllegalArgumentException.class, () -> client.greeting(null));
    }

    @Test
    void testGreetingWithEmptyName() {
        // GIVEN
        Mockito.when(serviceMock.isEven(0)).thenReturn(false);

        // WHEN
        assertThrows(IllegalArgumentException.class, () -> client.greeting(""));
    }


}
