package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidPlacaExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidPlacaException.becauseValueIsInvalid("ABC123");
        assertEquals("La placa del vehículo 'ABC123' no es válida.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidPlacaException.becauseValueIsInvalid("ABC123");
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldIncludeNullValueInMessage() {
        var exception = InvalidPlacaException.becauseValueIsInvalid(null);
        assertEquals("La placa del vehículo 'null' no es válida.", exception.getMessage());
    }
}