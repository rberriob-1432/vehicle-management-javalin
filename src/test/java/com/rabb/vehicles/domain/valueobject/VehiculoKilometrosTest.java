package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidKilometrosException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoKilometrosTest {

    @Test
    void shouldCreateKilometrosWithValidValue() {
        var kilometros = new VehiculoKilometros(50000);

        assertEquals(50000, kilometros.value());
    }

    @Test
    void shouldAcceptZeroKilometros() {
        var kilometros = new VehiculoKilometros(0);

        assertEquals(0, kilometros.value());
    }

    @Test
    void shouldThrowExceptionWhenKilometrosAreNegative() {
        assertThrows(InvalidKilometrosException.class,
                () -> new VehiculoKilometros(-1));
    }

    @Test
    void shouldReturnKilometrosAsString() {
        var kilometros = new VehiculoKilometros(50000);

        assertEquals("50000", kilometros.toString());
    }
}