package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VehiculoAlreadyExistsExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = VehiculoAlreadyExistsException.becausePlateAlreadyExists("ABC123");
        assertEquals("A vehicle with plate 'ABC123' already exists.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = VehiculoAlreadyExistsException.becausePlateAlreadyExists("ABC123");
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldIncludeNullPlateInMessage() {
        var exception = VehiculoAlreadyExistsException.becausePlateAlreadyExists(null);
        assertEquals("A vehicle with plate 'null' already exists.", exception.getMessage());
    }
}