package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidCredentialsExceptionTest {

    @Test
    void shouldCreateExceptionWhenCredentialsAreInvalid() {
        var exception = InvalidCredentialsException.becauseCredentialsAreInvalid();
        assertEquals("Correo o contraseña incorrectos.", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWhenUserIsNotActive() {
        var exception = InvalidCredentialsException.becauseUserIsNotActive();
        assertEquals("Tu cuenta no está activa. Contacta al administrador.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidCredentialsException.becauseCredentialsAreInvalid();
        assertInstanceOf(DomainException.class, exception);
    }
}