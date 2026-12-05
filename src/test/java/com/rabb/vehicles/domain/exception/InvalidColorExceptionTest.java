
package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidColorExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        InvalidColorException exception =
                InvalidColorException.becauseColorIsInvalid();

        assertEquals(
                "El color del vehículo es inválido.",
                exception.getMessage()
        );
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        InvalidColorException exception =
                InvalidColorException.becauseColorIsInvalid();

        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        InvalidColorException first =
                InvalidColorException.becauseColorIsInvalid();

        InvalidColorException second =
                InvalidColorException.becauseColorIsInvalid();

        assertEquals(first.getMessage(), second.getMessage());
    }
}
