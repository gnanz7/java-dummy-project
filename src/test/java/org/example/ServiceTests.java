package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
class ServiceTests {

    @Mock
    private Client client;

    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service(client);
    }

    @Test
    void isEven_GivenZero_ReturnsTrue() {
        // GIVEN - Context
        int input = 0;
        // WHEN - Action
        boolean result = service.isEven(input);
        // THEN - Assertion
        assertThat(result).isTrue();
    }

    @Test
    void isEven_GivenPositiveNumber_ReturnsTrue() {
        // GIVEN - Context
        int input = 2;
        // WHEN - Action
        boolean result = service.isEven(input);
        // THEN - Assertion
        assertThat(result).isTrue();
    }

    @Test
    void isEven_GivenNegativeNumber_ReturnsFalse() {
        // GIVEN - Context
        int input = -3;
        // WHEN - Action
        boolean result = service.isEven(input);
        // THEN - Assertion
        assertThat(result).isFalse();
    }
}
