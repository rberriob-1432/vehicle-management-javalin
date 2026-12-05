
package com.rabb.vehicles.domain.enums;

import com.rabb.vehicles.domain.exception.InvalidCategoriaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoCategoriaTest {

    @Test
    void shouldReturnAutomovilWhenValueIsAutomovil() {
        assertEquals(
                VehiculoCategoria.AUTOMOVIL,
                VehiculoCategoria.fromString("AUTOMOVIL")
        );
    }

    @Test
    void shouldReturnMotocicletaWhenValueIsMotocicleta() {
        assertEquals(
                VehiculoCategoria.MOTOCICLETA,
                VehiculoCategoria.fromString("MOTOCICLETA")
        );
    }

    @Test
    void shouldReturnCamionetaWhenValueIsCamioneta() {
        assertEquals(
                VehiculoCategoria.CAMIONETA,
                VehiculoCategoria.fromString("CAMIONETA")
        );
    }

    @Test
    void shouldReturnCamionWhenValueIsCamion() {
        assertEquals(
                VehiculoCategoria.CAMION,
                VehiculoCategoria.fromString("CAMION")
        );
    }

    @Test
    void shouldReturnBusWhenValueIsBus() {
        assertEquals(
                VehiculoCategoria.BUS,
                VehiculoCategoria.fromString("BUS")
        );
    }

    @Test
    void shouldReturnVanWhenValueIsVan() {
        assertEquals(
                VehiculoCategoria.VAN,
                VehiculoCategoria.fromString("VAN")
        );
    }

    @Test
    void shouldIgnoreCaseWhenConvertingValue() {
        assertEquals(
                VehiculoCategoria.AUTOMOVIL,
                VehiculoCategoria.fromString("automovil")
        );
    }

    @Test
    void shouldTrimWhitespaceWhenConvertingValue() {
        assertEquals(
                VehiculoCategoria.MOTOCICLETA,
                VehiculoCategoria.fromString("  MOTOCICLETA  ")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsInvalid() {
        assertThrows(
                InvalidCategoriaException.class,
                () -> VehiculoCategoria.fromString("AVION")
        );
    }

    @Test
    void shouldThrowNullPointerExceptionWhenValueIsNull() {
        assertThrows(
                NullPointerException.class,
                () -> VehiculoCategoria.fromString(null)
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsEmpty() {
        assertThrows(
                InvalidCategoriaException.class,
                () -> VehiculoCategoria.fromString("")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueContainsOnlyWhitespace() {
        assertThrows(
                InvalidCategoriaException.class,
                () -> VehiculoCategoria.fromString("   ")
        );
    }
}
