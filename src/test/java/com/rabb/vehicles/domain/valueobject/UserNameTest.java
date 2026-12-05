package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidUserNameException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserNameTest {

    @Test
    void shouldCreateUserNameWithValidValue() {
        var userName = new UserName("Carlos");

        assertEquals("Carlos", userName.value());
    }

    @Test
    void shouldTrimUserName() {
        var userName = new UserName(" Carlos ");

        assertEquals("Carlos", userName.value());
    }

    @Test
    void shouldAcceptMinimumLength() {
        var userName = new UserName("ABC");

        assertEquals("ABC", userName.value());
    }

    @Test
    void shouldThrowExceptionWhenUserNameIsEmpty() {
        assertThrows(InvalidUserNameException.class,
                () -> new UserName("   "));
    }

    @Test
    void shouldThrowExceptionWhenUserNameIsTooShort() {
        assertThrows(InvalidUserNameException.class,
                () -> new UserName("AB"));
    }

    @Test
    void shouldThrowExceptionWhenUserNameIsNull() {
        assertThrows(NullPointerException.class,
                () -> new UserName(null));
    }

    @Test
    void shouldReturnUserNameAsString() {
        var userName = new UserName("Carlos");

        assertEquals("Carlos", userName.toString());
    }
}