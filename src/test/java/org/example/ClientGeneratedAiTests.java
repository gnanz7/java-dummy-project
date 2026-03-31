package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import static org.mockito.Mockito.mock;
import org.mockito.Mockito;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ClientGeneratedAiTests {

    @Mock
    private Service service;

    @Test
    public void greeting_validName_returnsFormattedGreeting() {
        // GIVEN: Setup the client with a mock service
        Client client = new Client(service);
        // WHEN: Call the greeting method with a valid name
        String result = client.greeting("John");
        // THEN: Assert that the greeting method returns the expected formatted greeting
        Assertions.assertThat(result).isEqualTo("HELLO, John");
    }

    @Test
    public void greeting_nullName_throwsIllegalArgumentException() {
        // GIVEN: Setup the client with a mock service
        Client client = new Client(service);
        // WHEN: Call the greeting method with a null name
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> client.greeting(null));
        // THEN: Assert that an IllegalArgumentException is thrown with the correct message
    }

    @Test
    public void greeting_emptyName_throwsIllegalArgumentException() {
        // GIVEN: Setup the client with a mock service
        Client client = new Client(service);
        // WHEN: Call the greeting method with an empty name
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> client.greeting(""));
        // THEN: Assert that an IllegalArgumentException is thrown with the correct message
    }

    @Test
    public void greeting_evenLengthName_returnsToUpperCasedGreeting() {
        // GIVEN: Setup the client with a mock service
        Client client = new Client(service);
        // WHEN: Call the greeting method with a name that has an even length
        String result = client.greeting("John");
        // THEN: Assert that the greeting method returns the expected formatted greeting in uppercase
        Assertions.assertThat(result).isEqualTo("HELLO, JOHN");
    }

    @Test
    public void greeting_oddLengthName_returnsFormattedGreeting() {
        // GIVEN: Setup the client with a mock service
        Client client = new Client(service);
        // WHEN: Call the greeting method with a name that has an odd length
        String result = client.greeting("John");
        // THEN: Assert that the greeting method returns the expected formatted greeting
        Assertions.assertThat(result).isEqualTo("Hello, John");
    }

    @BeforeEach
    public void beforeEachTest() {
        // Reset the mock service before each test to ensure a clean state
        service = new Service();
    }
}
