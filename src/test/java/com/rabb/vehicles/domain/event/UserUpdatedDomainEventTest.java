package com.rabb.vehicles.domain.event;

import static org.junit.jupiter.api.Assertions.*;

import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.*;
import com.rabb.vehicles.domain.enums.UserRole;
import java.util.Map;
import org.junit.jupiter.api.Test;

class UserUpdatedDomainEventTest {

    @Test
    void shouldCreateEventWithCorrectName() {
        UserModel user = UserModel.create(
                new UserId("user-123"),
                new UserName("Carlos Perez"),
                new UserEmail("carlos@example.com"),
                UserPassword.fromPlainText("Password123"),
                UserRole.ADMIN
        );

        UserUpdatedDomainEvent event = new UserUpdatedDomainEvent(user);

        assertEquals("user.updated", event.getEventName());
    }

    @Test
    void shouldContainUpdatedUser() {
        UserModel user = UserModel.create(
                new UserId("user-123"),
                new UserName("Carlos Perez"),
                new UserEmail("carlos@example.com"),
                UserPassword.fromPlainText("Password123"),
                UserRole.ADMIN
        ).activate();

        UserUpdatedDomainEvent event = new UserUpdatedDomainEvent(user);

        assertEquals(user, event.getUser());
    }

    @Test
    void shouldGenerateCorrectPayload() {
        UserModel user = UserModel.create(
                new UserId("user-123"),
                new UserName("Carlos Perez"),
                new UserEmail("carlos@example.com"),
                UserPassword.fromPlainText("Password123"),
                UserRole.ADMIN
        ).activate();

        UserUpdatedDomainEvent event = new UserUpdatedDomainEvent(user);

        assertEquals(
                Map.of(
                        "id", "user-123",
                        "name", "Carlos Perez",
                        "email", "carlos@example.com",
                        "role", "ADMIN",
                        "status", "ACTIVE"
                ),
                event.payload()
        );
    }
}
