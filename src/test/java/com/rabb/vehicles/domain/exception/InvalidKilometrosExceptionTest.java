package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidKilometrosExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidKilometrosException.becauseKilometrosIsInvalid();
        assertEquals("El kilometraje no puede ser negativo.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidKilometrosException.becauseKilometrosIsInvalid();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        var first = InvalidKilometrosException.becauseKilometrosIsInvalid();
        var second = InvalidKilometrosException.becauseKilometrosIsInvalid();
        assertEquals(first.getMessage(), second.getMessage());
    }
}