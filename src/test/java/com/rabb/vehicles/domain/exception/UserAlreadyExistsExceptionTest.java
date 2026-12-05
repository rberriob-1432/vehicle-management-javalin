package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserAlreadyExistsExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = UserAlreadyExistsException.becauseEmailAlreadyExists("user@test.com");
        assertEquals("A user with email 'user@test.com' already exists.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = UserAlreadyExistsException.becauseEmailAlreadyExists("user@test.com");
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldIncludeNullEmailInMessage() {
        var exception = UserAlreadyExistsException.becauseEmailAlreadyExists(null);
        assertEquals("A user with email 'null' already exists.", exception.getMessage());
    }
}