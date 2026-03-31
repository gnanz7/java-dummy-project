package org.example;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;

import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServiceGeneratedAiTests {

    @Test
    void testCalculateSum() {
        ServiceGeneratedAi service = new ServiceGeneratedAi();
        int result = service.calculateSum(1, 2);
        assertEquals(3, result, "Sum should be 3");
    }

    @Test
    void testCalculateProduct() {
        ServiceGeneratedAi service = new ServiceGeneratedAi();
        int result = service.calculateProduct(2, 3);
        assertEquals(6, result, "Product should be 6");
    }

    @Test
    void testIsEven() {
        ServiceGeneratedAi service = new ServiceGeneratedAi();
        boolean result = service.isEven(4);
        assertTrue(result, "4 should be even");
    }

    @Test
    void testIsOdd() {
        ServiceGeneratedAi service = new ServiceGeneratedAi();
        boolean result = service.isOdd(5);
        assertTrue(result, "5 should be odd");
    }
}