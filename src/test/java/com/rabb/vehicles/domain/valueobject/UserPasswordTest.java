package com.rabb.vehicles.domain.valueobject;
import com.rabb.vehicles.domain.exception.InvalidUserPasswordException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserPasswordTest {

    @Test
    void shouldCreatePasswordFromPlainText() {
        var password = UserPassword.fromPlainText("Password123");

        assertNotNull(password.value());
        assertNotEquals("Password123", password.value());
    }

    @Test
    void shouldGenerateDifferentHashesForSamePassword() {
        var first = UserPassword.fromPlainText("Password123");
        var second = UserPassword.fromPlainText("Password123");

        assertNotEquals(first.value(), second.value());
    }

    @Test
    void shouldVerifyCorrectPassword() {
        var password = UserPassword.fromPlainText("Password123");

        assertTrue(password.verifyPlain("Password123"));
    }

    @Test
    void shouldRejectIncorrectPassword() {
        var password = UserPassword.fromPlainText("Password123");

        assertFalse(password.verifyPlain("WrongPassword"));
    }

    @Test
    void shouldTrimPlainTextPassword() {
        var password = UserPassword.fromPlainText(" Password123 ");

        assertTrue(password.verifyPlain("Password123"));
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsEmpty() {
        assertThrows(InvalidUserPasswordException.class,
                () -> UserPassword.fromPlainText("   "));
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsTooShort() {
        assertThrows(InvalidUserPasswordException.class,
                () -> UserPassword.fromPlainText("1234567"));
    }

    @Test
    void shouldThrowExceptionWhenPlainTextIsNull() {
        assertThrows(NullPointerException.class,
                () -> UserPassword.fromPlainText(null));
    }

    @Test
    void shouldCreatePasswordFromExistingHash() {
        var original = UserPassword.fromPlainText("Password123");
        var restored = UserPassword.fromHash(original.value());

        assertEquals(original, restored);
    }

    @Test
    void shouldThrowExceptionWhenHashIsNull() {
        assertThrows(NullPointerException.class,
                () -> UserPassword.fromHash(null));
    }

    @Test
    void shouldThrowExceptionWhenVerifiedPasswordIsNull() {
        var password = UserPassword.fromPlainText("Password123");

        assertThrows(NullPointerException.class,
                () -> password.verifyPlain(null));
    }

    @Test
    void shouldComparePasswordsByHash() {
        var first = UserPassword.fromHash("hash-value");
        var second = UserPassword.fromHash("hash-value");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenHashesAreDifferent() {
        var first = UserPassword.fromHash("hash-one");
        var second = UserPassword.fromHash("hash-two");

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualToNull() {
        var password = UserPassword.fromHash("hash-value");

        assertNotEquals(null, password);
    }
}