package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidColorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoColorTest {

    @Test
    void shouldCreateColorWithValidValue() {
        var color = new VehiculoColor("Rojo");

        assertEquals("Rojo", color.value());
    }

    @Test
    void shouldTrimColor() {
        var color = new VehiculoColor(" Rojo ");

        assertEquals("Rojo", color.value());
    }

    @Test
    void shouldThrowExceptionWhenColorIsEmpty() {
        assertThrows(InvalidColorException.class,
                () -> new VehiculoColor("   "));
    }

    @Test
    void shouldThrowExceptionWhenColorIsNull() {
        assertThrows(NullPointerException.class,
                () -> new VehiculoColor(null));
    }

    @Test
    void shouldReturnColorAsString() {
        var color = new VehiculoColor("Rojo");

        assertEquals("Rojo", color.toString());
    }
}