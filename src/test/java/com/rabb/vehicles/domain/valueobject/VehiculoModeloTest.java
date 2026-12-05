package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidModeloException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoModeloTest {

    @Test
    void shouldCreateModeloWithValidValue() {
        var modelo = new VehiculoModelo("Corolla");

        assertEquals("Corolla", modelo.value());
    }

    @Test
    void shouldTrimModelo() {
        var modelo = new VehiculoModelo(" Corolla ");

        assertEquals("Corolla", modelo.value());
    }

    @Test
    void shouldThrowExceptionWhenModeloIsEmpty() {
        assertThrows(InvalidModeloException.class,
                () -> new VehiculoModelo("   "));
    }

    @Test
    void shouldThrowExceptionWhenModeloIsNull() {
        assertThrows(NullPointerException.class,
                () -> new VehiculoModelo(null));
    }

    @Test
    void shouldReturnModeloAsString() {
        var modelo = new VehiculoModelo("Corolla");

        assertEquals("Corolla", modelo.toString());
    }
}