package com.rabb.vehicles.domain.valueobject;

import com.rabb.vehicles.domain.exception.InvalidCilindrajeException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoCilindrajeTest {

    @Test
    void shouldCreateCilindrajeWithValidValue() {
        var cilindraje = new VehiculoCilindraje(1600);

        assertEquals(1600, cilindraje.value());
    }

    @Test
    void shouldAcceptMinimumPositiveValue() {
        var cilindraje = new VehiculoCilindraje(1);

        assertEquals(1, cilindraje.value());
    }

    @Test
    void shouldThrowExceptionWhenCilindrajeIsZero() {
        assertThrows(InvalidCilindrajeException.class,
                () -> new VehiculoCilindraje(0));
    }

    @Test
    void shouldThrowExceptionWhenCilindrajeIsNegative() {
        assertThrows(InvalidCilindrajeException.class,
                () -> new VehiculoCilindraje(-100));
    }

    @Test
    void shouldReturnCilindrajeWithUnit() {
        var cilindraje = new VehiculoCilindraje(1600);

        assertEquals("1600 cc", cilindraje.toString());
    }
}