package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidPlacaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoPlacaTest {

    @Test
    void shouldCreatePlacaWithValidValue() {
        var placa = new VehiculoPlaca("ABC123");

        assertEquals("ABC123", placa.value());
    }

    @Test
    void shouldNormalizePlacaToUpperCase() {
        var placa = new VehiculoPlaca("abc123");

        assertEquals("ABC123", placa.value());
    }

    @Test
    void shouldTrimPlaca() {
        var placa = new VehiculoPlaca(" ABC123 ");

        assertEquals("ABC123", placa.value());
    }

    @Test
    void shouldAcceptMinimumLength() {
        var placa = new VehiculoPlaca("ABC12");

        assertEquals("ABC12", placa.value());
    }

    @Test
    void shouldAcceptMaximumLength() {
        var placa = new VehiculoPlaca("ABC1234");

        assertEquals("ABC1234", placa.value());
    }

    @Test
    void shouldThrowExceptionWhenPlacaIsEmpty() {
        assertThrows(InvalidPlacaException.class,
                () -> new VehiculoPlaca("   "));
    }

    @Test
    void shouldThrowExceptionWhenPlacaIsTooShort() {
        assertThrows(InvalidPlacaException.class,
                () -> new VehiculoPlaca("ABC1"));
    }

    @Test
    void shouldThrowExceptionWhenPlacaIsTooLong() {
        assertThrows(InvalidPlacaException.class,
                () -> new VehiculoPlaca("ABC12345"));
    }

    @Test
    void shouldThrowExceptionWhenPlacaContainsSpecialCharacters() {
        assertThrows(InvalidPlacaException.class,
                () -> new VehiculoPlaca("ABC-123"));
    }

    @Test
    void shouldThrowExceptionWhenPlacaIsNull() {
        assertThrows(NullPointerException.class,
                () -> new VehiculoPlaca(null));
    }

    @Test
    void shouldReturnPlacaAsString() {
        var placa = new VehiculoPlaca("ABC123");

        assertEquals("ABC123", placa.toString());
    }
}