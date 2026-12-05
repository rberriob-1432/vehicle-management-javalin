package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VehiculoNotFoundExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = VehiculoNotFoundException.becausePlateWasNotFound("ABC123");
        assertEquals("The vehicle with plate 'ABC123' was not found.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = VehiculoNotFoundException.becausePlateWasNotFound("ABC123");
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldIncludeNullPlateInMessage() {
        var exception = VehiculoNotFoundException.becausePlateWasNotFound(null);
        assertEquals("The vehicle with plate 'null' was not found.", exception.getMessage());
    }
}