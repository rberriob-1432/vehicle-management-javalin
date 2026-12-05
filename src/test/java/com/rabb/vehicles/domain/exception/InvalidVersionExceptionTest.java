package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidVersionExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidVersionException.becauseVersionIsInvalid();
        assertEquals("La versión del vehículo es inválida.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidVersionException.becauseVersionIsInvalid();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        var first = InvalidVersionException.becauseVersionIsInvalid();
        var second = InvalidVersionException.becauseVersionIsInvalid();
        assertEquals(first.getMessage(), second.getMessage());
    }
}