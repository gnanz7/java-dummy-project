package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;



class ClientGeneratedAiTests {

    private Service serviceMock;
    private Client client;

    @BeforeEach
    void setUp() {
        serviceMock = Mockito.mock(Service.class);
        client = new Client(serviceMock);
    }

    @Test
    void greetingWithValidNameAndEvenLength() {
        // GIVEN
        Mockito.when(serviceMock.isEven(6)).thenReturn(true);
        // WHEN
        String greeting = client.greeting("John");
        // THEN
        assertThat(greeting).isEqualTo("HELLO, JOHN");
    }

    @Test
    void greetingWithValidNameAndOddLength() {
        // GIVEN
        Mockito.when(serviceMock.isEven(5)).thenReturn(false);
        // WHEN
        String greeting = client.greeting("Jane");
        // THEN
        assertThat(greeting).isEqualTo("Hello, Jane");
    }

    @Test
    void greetingWithNullName() {
        // GIVEN
        // WHEN
        Exception exception =  assertThrows(IllegalArgumentException.class, () -> client.greeting(null));
        // THEN
        assertThat(exception.getMessage()).isEqualTo("'name' must not be null or empty");
    }

    @Test
    void greetingWithEmptyName() {
        // GIVEN
        // WHEN
        Exception exception =  assertThrows(IllegalArgumentException.class, () -> client.greeting(""));
        // THEN
        assertThat(exception.getMessage()).isEqualTo("'name' must not be null or empty");
    }

}
