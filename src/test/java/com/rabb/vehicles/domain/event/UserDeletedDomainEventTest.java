package com.rabb.vehicles.domain.event;

import static org.junit.jupiter.api.Assertions.*;

import com.rabb.vehicles.domain.valueobject.UserId;
import java.util.Map;
import org.junit.jupiter.api.Test;

class UserDeletedDomainEventTest {

    @Test
    void shouldCreateEventWithCorrectName() {
        UserDeletedDomainEvent event =
                new UserDeletedDomainEvent(new UserId("user-123"));

        assertEquals("user.deleted", event.getEventName());
    }

    @Test
    void shouldContainUserId() {
        UserId userId = new UserId("user-123");

        UserDeletedDomainEvent event =
                new UserDeletedDomainEvent(userId);

        assertEquals(userId, event.getUserId());
    }

    @Test
    void shouldGenerateCorrectPayload() {
        UserDeletedDomainEvent event =
                new UserDeletedDomainEvent(new UserId("user-123"));

        assertEquals(
                Map.of("id", "user-123"),
                event.payload()
        );
    }
}
