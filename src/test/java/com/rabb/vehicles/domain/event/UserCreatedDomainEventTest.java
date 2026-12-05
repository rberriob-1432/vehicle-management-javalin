package com.rabb.vehicles.domain.event;

import static org.junit.jupiter.api.Assertions.*;

import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.*;
import com.rabb.vehicles.domain.enums.UserRole;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UserCreatedDomainEventTest {

    private UserModel user;

    @BeforeEach
    void setUp() {
        user = UserModel.create(
                new UserId("user-123"),
                new UserName("Carlos Perez"),
                new UserEmail("carlos@example.com"),
                UserPassword.fromPlainText("Password123"),
                UserRole.ADMIN
        );
    }

    @Test
    void shouldCreateEventWithCorrectName() {
        UserCreatedDomainEvent event = new UserCreatedDomainEvent(user);

        assertEquals("user.created", event.getEventName());
    }

    @Test
    void shouldContainUser() {
        UserCreatedDomainEvent event = new UserCreatedDomainEvent(user);

        assertEquals(user, event.getUser());
    }

    @Test
    void shouldGenerateCorrectPayload() {
        UserCreatedDomainEvent event = new UserCreatedDomainEvent(user);

        Map<String, String> expected = Map.of(
                "id", "user-123",
                "name", "Carlos Perez",
                "email", "carlos@example.com",
                "role", "ADMIN",
                "status", "PENDING"
        );

        assertEquals(expected, event.payload());
    }

    @Test
    void shouldHaveOccurrenceDate() {
        UserCreatedDomainEvent event = new UserCreatedDomainEvent(user);

        assertNotNull(event.getOccurredOn());
    }
}
