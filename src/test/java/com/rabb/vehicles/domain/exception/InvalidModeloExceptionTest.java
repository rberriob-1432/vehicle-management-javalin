package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidModeloExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidModeloException.becauseModeloIsInvalid();
        assertEquals("El modelo del vehículo es inválido.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidModeloException.becauseModeloIsInvalid();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        var first = InvalidModeloException.becauseModeloIsInvalid();
        var second = InvalidModeloException.becauseModeloIsInvalid();
        assertEquals(first.getMessage(), second.getMessage());
    }
}