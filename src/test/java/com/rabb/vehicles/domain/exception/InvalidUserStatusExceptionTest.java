package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidUserStatusExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidUserStatusException.becauseValueIsInvalid("UNKNOWN");
        assertEquals("The user status 'UNKNOWN' is not valid.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidUserStatusException.becauseValueIsInvalid("UNKNOWN");
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldIncludeNullValueInMessage() {
        var exception = InvalidUserStatusException.becauseValueIsInvalid(null);
        assertEquals("The user status 'null' is not valid.", exception.getMessage());
    }
}