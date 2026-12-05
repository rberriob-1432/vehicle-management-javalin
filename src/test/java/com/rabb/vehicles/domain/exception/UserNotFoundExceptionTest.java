package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserNotFoundExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = UserNotFoundException.becauseIdWasNotFound("user-123");
        assertEquals("The user with id 'user-123' was not found.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = UserNotFoundException.becauseIdWasNotFound("user-123");
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldIncludeNullIdInMessage() {
        var exception = UserNotFoundException.becauseIdWasNotFound(null);
        assertEquals("The user with id 'null' was not found.", exception.getMessage());
    }
}