package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidUserEmailExceptionTest {

    @Test
    void shouldCreateExceptionWhenEmailIsEmpty() {
        var exception = InvalidUserEmailException.becauseValueIsEmpty();
        assertEquals("The user email must not be empty.", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWhenEmailFormatIsInvalid() {
        var exception = InvalidUserEmailException.becauseFormatIsInvalid("invalid-email");
        assertEquals("The user email format is invalid: 'invalid-email'.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidUserEmailException.becauseValueIsEmpty();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldIncludeNullEmailInMessage() {
        var exception = InvalidUserEmailException.becauseFormatIsInvalid(null);
        assertEquals("The user email format is invalid: 'null'.", exception.getMessage());
    }
}