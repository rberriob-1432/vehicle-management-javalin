package com.rabb.vehicles.domain.enums;

import com.rabb.vehicles.domain.exception.InvalidUserStatusException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserStatusTest {

    @Test
    void shouldReturnActiveWhenValueIsActive() {
        assertEquals(UserStatus.ACTIVE, UserStatus.fromString("ACTIVE"));
    }

    @Test
    void shouldReturnInactiveWhenValueIsInactive() {
        assertEquals(UserStatus.INACTIVE, UserStatus.fromString("INACTIVE"));
    }

    @Test
    void shouldReturnPendingWhenValueIsPending() {
        assertEquals(UserStatus.PENDING, UserStatus.fromString("PENDING"));
    }

    @Test
    void shouldReturnBlockedWhenValueIsBlocked() {
        assertEquals(UserStatus.BLOCKED, UserStatus.fromString("BLOCKED"));
    }

    @Test
    void shouldIgnoreCaseWhenConvertingValue() {
        assertEquals(UserStatus.ACTIVE, UserStatus.fromString("active"));
        assertEquals(UserStatus.INACTIVE, UserStatus.fromString("Inactive"));
        assertEquals(UserStatus.PENDING, UserStatus.fromString("pending"));
        assertEquals(UserStatus.BLOCKED, UserStatus.fromString("blocked"));
    }

    @Test
    void shouldThrowExceptionWhenValueIsInvalid() {
        assertThrows(
                InvalidUserStatusException.class,
                () -> UserStatus.fromString("UNKNOWN")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsEmpty() {
        assertThrows(
                InvalidUserStatusException.class,
                () -> UserStatus.fromString("")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsNull() {
        assertThrows(
                InvalidUserStatusException.class,
                () -> UserStatus.fromString(null)
        );
    }
}
