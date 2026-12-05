package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidNumPuertasException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoNumPuertasTest {

    @Test
    void shouldCreateNumPuertasWithValidValue() {
        var puertas = new VehiculoNumPuertas(4);

        assertEquals(4, puertas.value());
    }

    @Test
    void shouldAcceptZeroDoors() {
        var puertas = new VehiculoNumPuertas(0);

        assertEquals(0, puertas.value());
    }

    @Test
    void shouldThrowExceptionWhenNumPuertasIsNegative() {
        assertThrows(InvalidNumPuertasException.class,
                () -> new VehiculoNumPuertas(-1));
    }

    @Test
    void shouldReturnNumPuertasAsString() {
        var puertas = new VehiculoNumPuertas(4);

        assertEquals("4", puertas.toString());
    }
}