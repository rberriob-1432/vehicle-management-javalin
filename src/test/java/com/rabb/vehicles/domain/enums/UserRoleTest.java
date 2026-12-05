package com.rabb.vehicles.domain.enums;

import com.rabb.vehicles.domain.exception.InvalidUserRoleException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserRoleTest {

    @Test
    void shouldReturnAdminWhenValueIsAdmin() {
        assertEquals(UserRole.ADMIN, UserRole.fromString("ADMIN"));
    }

    @Test
    void shouldReturnMemberWhenValueIsMember() {
        assertEquals(UserRole.MEMBER, UserRole.fromString("MEMBER"));
    }

    @Test
    void shouldReturnReviewerWhenValueIsReviewer() {
        assertEquals(UserRole.REVIEWER, UserRole.fromString("REVIEWER"));
    }

    @Test
    void shouldIgnoreCaseWhenConvertingValue() {
        assertEquals(UserRole.ADMIN, UserRole.fromString("admin"));
        assertEquals(UserRole.MEMBER, UserRole.fromString("Member"));
        assertEquals(UserRole.REVIEWER, UserRole.fromString("reviewer"));
    }

    @Test
    void shouldThrowExceptionWhenValueIsInvalid() {
        assertThrows(
                InvalidUserRoleException.class,
                () -> UserRole.fromString("UNKNOWN")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsEmpty() {
        assertThrows(
                InvalidUserRoleException.class,
                () -> UserRole.fromString("")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsNull() {
        assertThrows(
                InvalidUserRoleException.class,
                () -> UserRole.fromString(null)
        );
    }
}
