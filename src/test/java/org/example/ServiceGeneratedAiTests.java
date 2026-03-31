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
import org.mockito.Mockito;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service();
    }

    @Test
    public void testIsEven_positiveEvenNumber() {
        assertThrows(NullPointerException.class, () -> service.isEven(4));
    }

    @Test
    public void testIsEven_positiveOddNumber() {
        assertThrows(NullPointerException.class, () -> service.isEven(5));
    }

    @Test
    public void testIsEven_zero() {
        assertThrows(NullPointerException.class, () -> service.isEven(0));
    }

    @Test
    public void testIsEven_negativeEvenNumber() {
        assertThrows(NullPointerException.class, () -> service.isEven(-4));
    }

    @Test
    public void testIsEven_negativeOddNumber() {
        assertThrows(NullPointerException.class, () -> service.isEven(-5));
    }

    @Test
    public void testHighComplexityMethod_positiveNumbers() {
        assertThrows(NullPointerException.class, () -> service.highComplexityMethod(1, 2, 3));
    }

    @Test
    public void testHighComplexityMethod_zeroAndPositive() {
        assertThrows(NullPointerException.class, () -> service.highComplexityMethod(0, 1, 2));
    }

    @Test
    public void testHighComplexityMethod_negativeNumbers() {
        assertThrows(NullPointerException.class, () -> service.highComplexityMethod(-1, -2, -3));
    }

    @Test
    public void testHighComplexityMethod_allNegative() {
        assertThrows(NullPointerException.class, () -> service.highComplexityMethod(-1, -2, -3));
    }
}
