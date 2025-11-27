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

import static org.junit.jupiter.api.Assertions.*;

class ClientGeneratedAiTests {

    private Service service;
    private Client client;

    @BeforeEach
    void setUp() {
        service = Mockito.mock(Service.class);
        client = new Client(service);
    }

    @Test
    void greeting_withValidName_returnsGreetingInUppercaseIfLengthIsEven() {
        // GIVEN
        Mockito.when(service.isEven(4)).thenReturn(true);
        // WHEN
        String result = client.greeting("John");
        // THEN
        assertEquals("HELLO, JOHN", result);
    }

    @Test
    void greeting_withValidName_returnsGreetingInLowerCaseIfLengthIsOdd() {
        // GIVEN
        Mockito.when(service.isEven(5)).thenReturn(false);
        // WHEN
        String result = client.greeting("Jane");
        // THEN
        assertEquals("Hello, Jane", result);
    }

    @Test
    void greeting_withNullName_throwsIllegalArgumentException() {
        // GIVEN
        // WHEN
        assertThrows(IllegalArgumentException.class, () -> client.greeting(null));
        // THEN
    }

    @Test
    void greeting_withEmptyName_throwsIllegalArgumentException() {
        // GIVEN
        // WHEN
        var exception = assertThrows(IllegalArgumentException.class, () -> client.greeting(""));
        // THEN
        assertEquals("'name' must not be null or empty", exception.getMessage()); 
    }


}
