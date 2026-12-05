package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidCilindrajeExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        InvalidCilindrajeException exception =
                InvalidCilindrajeException.becauseCilindrajeIsInvalid();

        assertEquals(
                "El cilindraje debe ser mayor que cero.",
                exception.getMessage()
        );
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        InvalidCilindrajeException exception =
                InvalidCilindrajeException.becauseCilindrajeIsInvalid();

        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        InvalidCilindrajeException first =
                InvalidCilindrajeException.becauseCilindrajeIsInvalid();

        InvalidCilindrajeException second =
                InvalidCilindrajeException.becauseCilindrajeIsInvalid();

        assertEquals(first.getMessage(), second.getMessage());
    }
}
