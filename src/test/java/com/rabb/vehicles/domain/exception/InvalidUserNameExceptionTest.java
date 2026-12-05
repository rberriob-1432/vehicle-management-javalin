package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidUserNameExceptionTest {

    @Test
    void shouldCreateExceptionWhenNameIsEmpty() {
        var exception = InvalidUserNameException.becauseValueIsEmpty();
        assertEquals("The user name must not be empty.", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWhenNameIsTooShort() {
        var exception = InvalidUserNameException.becauseLengthIsTooShort(3);
        assertEquals("The user name must have at least 3 characters.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidUserNameException.becauseValueIsEmpty();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldFormatMinimumLengthInMessage() {
        var exception = InvalidUserNameException.becauseLengthIsTooShort(8);
        assertEquals("The user name must have at least 8 characters.", exception.getMessage());
    }
}