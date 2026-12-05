package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidMarcaExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidMarcaException.becauseMarcaIsInvalid();
        assertEquals("La marca del vehículo es inválida.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidMarcaException.becauseMarcaIsInvalid();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        var first = InvalidMarcaException.becauseMarcaIsInvalid();
        var second = InvalidMarcaException.becauseMarcaIsInvalid();
        assertEquals(first.getMessage(), second.getMessage());
    }
}