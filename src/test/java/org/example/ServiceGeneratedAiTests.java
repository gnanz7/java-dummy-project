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

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    public void setUp() {
        service = new Service();
    }

    @Test
    public void shouldReturnTrueWhenInputIsEven() {
        boolean result = service.isEven(4);
        assertTrue(result);
    }

    @Test
    public void shouldPrintCorrectMessageForPositiveInput() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        service.printMessage(1, 2, 3);

        String output = outputStream.toString();
        assertTrue(output.contains("a is positive"));
        assertTrue(output.contains("b is positive"));
        assertTrue(output.contains("c is positive"));
    }

    @Test
    public void shouldPrintCorrectMessageForNegativeInput() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        service.printMessage(-1, -2, -3);

        String output = outputStream.toString();
        assertTrue(output.contains("a is negative"));
        assertTrue(output.contains("b is negative"));
        assertTrue(output.contains("c is negative"));
    }
}
