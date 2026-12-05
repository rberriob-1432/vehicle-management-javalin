package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidUserRoleExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidUserRoleException.becauseValueIsInvalid("UNKNOWN");
        assertEquals("The user role 'UNKNOWN' is not valid.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidUserRoleException.becauseValueIsInvalid("UNKNOWN");
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldIncludeNullValueInMessage() {
        var exception = InvalidUserRoleException.becauseValueIsInvalid(null);
        assertEquals("The user role 'null' is not valid.", exception.getMessage());
    }
}