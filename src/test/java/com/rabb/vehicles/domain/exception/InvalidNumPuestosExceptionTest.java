package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidNumPuestosExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidNumPuestosException.becauseNumPuestosIsInvalid();
        assertEquals("El número de puestos debe ser mayor que cero.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidNumPuestosException.becauseNumPuestosIsInvalid();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        var first = InvalidNumPuestosException.becauseNumPuestosIsInvalid();
        var second = InvalidNumPuestosException.becauseNumPuestosIsInvalid();
        assertEquals(first.getMessage(), second.getMessage());
    }
}