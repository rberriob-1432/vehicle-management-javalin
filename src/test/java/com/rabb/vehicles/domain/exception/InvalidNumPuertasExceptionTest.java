package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidNumPuertasExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidNumPuertasException.becauseNumPuertasIsInvalid();
        assertEquals("El número de puertas es inválido.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidNumPuertasException.becauseNumPuertasIsInvalid();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        var first = InvalidNumPuertasException.becauseNumPuertasIsInvalid();
        var second = InvalidNumPuertasException.becauseNumPuertasIsInvalid();
        assertEquals(first.getMessage(), second.getMessage());
    }
}