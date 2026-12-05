package com.rabb.vehicles.domain.model;

import com.rabb.vehicles.domain.enums.UserRole;
import com.rabb.vehicles.domain.enums.UserStatus;
import com.rabb.vehicles.domain.valueobject.UserEmail;
import com.rabb.vehicles.domain.valueobject.UserId;
import com.rabb.vehicles.domain.valueobject.UserName;
import com.rabb.vehicles.domain.valueobject.UserPassword;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserModelTest {

    private UserId id;
    private UserName name;
    private UserEmail email;
    private UserPassword password;
    private UserRole role;

    @BeforeEach
    void setUp() {
        id = new UserId("user-123");
        name = new UserName("Carlos Perez");
        email = new UserEmail("carlos@example.com");
        password = UserPassword.fromPlainText("Password123");
        role = UserRole.ADMIN;
    }

    @Test
    void shouldCreateUserWithPendingStatus() {
        UserModel user = UserModel.create(
                id, name, email, password, role
        );

        assertNotNull(user);
        assertEquals(id, user.getId());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
        assertEquals(role, user.getRole());
        assertEquals(UserStatus.PENDING, user.getStatus());
    }

    @Test
    void shouldActivateUser() {
        UserModel user = UserModel.create(
                id, name, email, password, role
        );

        UserModel activatedUser = user.activate();

        assertEquals(UserStatus.ACTIVE, activatedUser.getStatus());
    }

    @Test
    void shouldDeactivateUser() {
        UserModel user = UserModel.create(
                id, name, email, password, role
        );

        UserModel deactivatedUser = user.deactivate();

        assertEquals(UserStatus.INACTIVE, deactivatedUser.getStatus());
    }

    @Test
    void shouldReturnNewInstanceWhenActivating() {
        UserModel user = UserModel.create(
                id, name, email, password, role
        );

        UserModel activatedUser = user.activate();

        assertNotSame(user, activatedUser);
        assertEquals(UserStatus.PENDING, user.getStatus());
        assertEquals(UserStatus.ACTIVE, activatedUser.getStatus());
    }

    @Test
    void shouldReturnNewInstanceWhenDeactivating() {
        UserModel user = UserModel.create(
                id, name, email, password, role
        );

        UserModel deactivatedUser = user.deactivate();

        assertNotSame(user, deactivatedUser);
        assertEquals(UserStatus.PENDING, user.getStatus());
        assertEquals(UserStatus.INACTIVE, deactivatedUser.getStatus());
    }

    @Test
    void shouldPreserveUserInformationWhenActivating() {
        UserModel user = UserModel.create(
                id, name, email, password, role
        );

        UserModel activatedUser = user.activate();

        assertEquals(user.getId(), activatedUser.getId());
        assertEquals(user.getName(), activatedUser.getName());
        assertEquals(user.getEmail(), activatedUser.getEmail());
        assertEquals(user.getPassword(), activatedUser.getPassword());
        assertEquals(user.getRole(), activatedUser.getRole());
    }

    @Test
    void shouldPreserveUserInformationWhenDeactivating() {
        UserModel user = UserModel.create(
                id, name, email, password, role
        );

        UserModel deactivatedUser = user.deactivate();

        assertEquals(user.getId(), deactivatedUser.getId());
        assertEquals(user.getName(), deactivatedUser.getName());
        assertEquals(user.getEmail(), deactivatedUser.getEmail());
        assertEquals(user.getPassword(), deactivatedUser.getPassword());
        assertEquals(user.getRole(), deactivatedUser.getRole());
    }

    @Test
    void shouldBeEqualWhenAllAttributesAreEqual() {
        UserModel first = UserModel.create(
                id, name, email, password, role
        );

        UserModel second = UserModel.create(
                id, name, email, password, role
        );

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenAttributesAreDifferent() {
        UserModel first = UserModel.create(
                id, name, email, password, role
        );

        UserModel second = first.activate();

        assertNotEquals(first, second);
    }
}
