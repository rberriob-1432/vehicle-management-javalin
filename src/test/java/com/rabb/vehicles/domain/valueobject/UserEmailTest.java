package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidUserEmailException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserEmailTest {

    @Test
    void shouldCreateEmailWithValidValue() {
        var email = new UserEmail("user@test.com");

        assertEquals("user@test.com", email.value());
    }

    @Test
    void shouldNormalizeEmailToLowerCase() {
        var email = new UserEmail("USER@TEST.COM");

        assertEquals("user@test.com", email.value());
    }

    @Test
    void shouldTrimEmail() {
        var email = new UserEmail(" user@test.com ");

        assertEquals("user@test.com", email.value());
    }

    @Test
    void shouldThrowExceptionWhenEmailIsEmpty() {
        assertThrows(InvalidUserEmailException.class,
                () -> new UserEmail("   "));
    }

    @Test
    void shouldThrowExceptionWhenEmailFormatIsInvalid() {
        assertThrows(InvalidUserEmailException.class,
                () -> new UserEmail("invalid-email"));
    }

    @Test
    void shouldThrowExceptionWhenEmailIsNull() {
        assertThrows(NullPointerException.class,
                () -> new UserEmail(null));
    }

    @Test
    void shouldReturnEmailAsString() {
        var email = new UserEmail("user@test.com");

        assertEquals("user@test.com", email.toString());
    }
}