package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidMarcaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoMarcaTest {

    @Test
    void shouldCreateMarcaWithValidValue() {
        var marca = new VehiculoMarca("Toyota");

        assertEquals("Toyota", marca.value());
    }

    @Test
    void shouldTrimMarca() {
        var marca = new VehiculoMarca(" Toyota ");

        assertEquals("Toyota", marca.value());
    }

    @Test
    void shouldThrowExceptionWhenMarcaIsEmpty() {
        assertThrows(InvalidMarcaException.class,
                () -> new VehiculoMarca("   "));
    }

    @Test
    void shouldThrowExceptionWhenMarcaIsNull() {
        assertThrows(NullPointerException.class,
                () -> new VehiculoMarca(null));
    }

    @Test
    void shouldReturnMarcaAsString() {
        var marca = new VehiculoMarca("Toyota");

        assertEquals("Toyota", marca.toString());
    }
}