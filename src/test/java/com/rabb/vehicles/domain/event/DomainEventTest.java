package com.rabb.vehicles.domain.event;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DomainEventTest {

    @Test
    void shouldCreateEventWithNameAndOccurrenceDate() {
        LocalDateTime before = LocalDateTime.now();

        DomainEvent event = new DomainEvent("test.event") {
            @Override
            public Map<String, String> payload() {
                return Map.of();
            }
        };

        LocalDateTime after = LocalDateTime.now();

        assertEquals("test.event", event.getEventName());
        assertNotNull(event.getOccurredOn());
        assertFalse(event.getOccurredOn().isBefore(before));
        assertFalse(event.getOccurredOn().isAfter(after));
    }

    @Test
    void shouldReturnPayloadFromConcreteImplementation() {
        DomainEvent event = new DomainEvent("test.event") {
            @Override
            public Map<String, String> payload() {
                return Map.of("id", "123");
            }
        };

        assertEquals(Map.of("id", "123"), event.payload());
    }
}
