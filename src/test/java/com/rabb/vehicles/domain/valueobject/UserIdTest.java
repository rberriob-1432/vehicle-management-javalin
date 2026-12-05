package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidUserIdException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserIdTest {

    @Test
    void shouldCreateUserIdWithValidValue() {
        var userId = new UserId("user-123");

        assertEquals("user-123", userId.value());
    }

    @Test
    void shouldTrimUserId() {
        var userId = new UserId(" user-123 ");

        assertEquals("user-123", userId.value());
    }

    @Test
    void shouldThrowExceptionWhenUserIdIsEmpty() {
        assertThrows(InvalidUserIdException.class,
                () -> new UserId("   "));
    }

    @Test
    void shouldThrowExceptionWhenUserIdIsNull() {
        assertThrows(NullPointerException.class,
                () -> new UserId(null));
    }

    @Test
    void shouldReturnUserIdAsString() {
        var userId = new UserId("user-123");

        assertEquals("user-123", userId.toString());
    }
}