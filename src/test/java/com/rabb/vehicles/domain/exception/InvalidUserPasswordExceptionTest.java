package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidUserPasswordExceptionTest {

    @Test
    void shouldCreateExceptionWhenPasswordIsEmpty() {
        var exception = InvalidUserPasswordException.becauseValueIsEmpty();
        assertEquals("The user password must not be empty.", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWhenPasswordIsTooShort() {
        var exception = InvalidUserPasswordException.becauseLengthIsTooShort(8);
        assertEquals("The user password must have at least 8 characters.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidUserPasswordException.becauseValueIsEmpty();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldFormatMinimumLengthInMessage() {
        var exception = InvalidUserPasswordException.becauseLengthIsTooShort(12);
        assertEquals("The user password must have at least 12 characters.", exception.getMessage());
    }
}