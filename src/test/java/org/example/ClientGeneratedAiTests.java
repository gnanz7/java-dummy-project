package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
    void greeting_withValidName_returnsGreetingInUppercaseIfLengthIsEven() {
        // GIVEN
        Mockito.when(serviceMock.isEven(4)).thenReturn(true);

        // WHEN 
        String greeting = client.greeting("John");

        // THEN
        assertEquals("HELLO, JOHN", greeting);
    }

    @Test
    void greeting_withValidName_returnsGreetingInLowercaseIfLengthIsOdd() {
        // GIVEN
        Mockito.when(serviceMock.isEven(5)).thenReturn(false);

        // WHEN 
        String greeting = client.greeting("Jane");

        // THEN
        assertEquals("Hello, Jane", greeting);
    }

    @Test
    void test_GreetingThrowsExceptionForNullName() {
        // GIVEN

        // WHEN // Call the greeting method with a null name to trigger an exception
        assertThrows(IllegalArgumentException.class, () -> client.greeting(null)); 

        // THEN  // Assert (already handled by assertThrows)
    }

    @Test
    void test_GreetingThrowsExceptionForEmptyName() {
        // GIVEN

        // WHEN // Call the greeting method with an empty string to trigger an exception
        assertThrows(IllegalArgumentException.class, () -> client.greeting("")); 

        // THEN  // Assert (already handled by assertThrows)
    }
}
