
package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidCategoriaExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        InvalidCategoriaException exception =
                InvalidCategoriaException.becauseValueIsInvalid("AVION");

        assertEquals(
                "La categoría del vehículo 'AVION' no es válida.",
                exception.getMessage()
        );
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        InvalidCategoriaException exception =
                InvalidCategoriaException.becauseValueIsInvalid("AVION");

        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldPreserveInvalidValueInMessage() {
        String categoria = "BARCO";

        InvalidCategoriaException exception =
                InvalidCategoriaException.becauseValueIsInvalid(categoria);

        assertTrue(exception.getMessage().contains(categoria));
    }

    @Test
    void shouldCreateMessageWhenValueIsNull() {
        InvalidCategoriaException exception =
                InvalidCategoriaException.becauseValueIsInvalid(null);

        assertEquals(
                "La categoría del vehículo 'null' no es válida.",
                exception.getMessage()
        );
    }
}
