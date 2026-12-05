package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidVersionException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoVersionTest {

    @Test
    void shouldCreateVersionWithValidValue() {
        var version = new VehiculoVersion("XLE");

        assertEquals("XLE", version.value());
    }

    @Test
    void shouldTrimVersion() {
        var version = new VehiculoVersion(" XLE ");

        assertEquals("XLE", version.value());
    }

    @Test
    void shouldThrowExceptionWhenVersionIsEmpty() {
        assertThrows(InvalidVersionException.class,
                () -> new VehiculoVersion("   "));
    }

    @Test
    void shouldThrowExceptionWhenVersionIsNull() {
        assertThrows(NullPointerException.class,
                () -> new VehiculoVersion(null));
    }

    @Test
    void shouldReturnVersionAsString() {
        var version = new VehiculoVersion("XLE");

        assertEquals("XLE", version.toString());
    }
}