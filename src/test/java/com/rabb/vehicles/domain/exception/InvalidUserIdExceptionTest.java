package com.rabb.vehicles.domain.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidUserIdExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidUserIdException.becauseValueIsEmpty();
        assertEquals("The user id must not be empty.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidUserIdException.becauseValueIsEmpty();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        var first = InvalidUserIdException.becauseValueIsEmpty();
        var second = InvalidUserIdException.becauseValueIsEmpty();
        assertEquals(first.getMessage(), second.getMessage());
    }
}