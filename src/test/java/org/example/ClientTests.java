package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ClientTests {

    private Service service;
    private Client client;

    @BeforeEach
    void setUp() {
        service = mock(Service.class);
        client = new Client(service);
    }

    @Test
    void testGreetHappyPath() {
        when(service.getName()).thenReturn("World");
        String greeting = client.greet();
        assertThat(greeting).isEqualTo("Hello World!");
    }

    @Test
    void testGreetSadPath() {
        when(service.getName()).thenReturn("");
        String greeting = client.greet();
        assertThat(greeting).isEqualTo("Hello Unknown!");
    }
}
