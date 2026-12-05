
package com.rabb.vehicles.domain.enums;

import com.rabb.vehicles.domain.exception.InvalidCombustibleException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoCombustibleTest {

    @Test
    void shouldReturnGasolinaWhenValueIsGasolina() {
        assertEquals(
                VehiculoCombustible.GASOLINA,
                VehiculoCombustible.fromString("GASOLINA")
        );
    }

    @Test
    void shouldReturnDieselWhenValueIsDiesel() {
        assertEquals(
                VehiculoCombustible.DIESEL,
                VehiculoCombustible.fromString("DIESEL")
        );
    }

    @Test
    void shouldReturnGasNaturalWhenValueIsGasNatural() {
        assertEquals(
                VehiculoCombustible.GAS_NATURAL,
                VehiculoCombustible.fromString("GAS_NATURAL")
        );
    }

    @Test
    void shouldReturnGlpWhenValueIsGlp() {
        assertEquals(
                VehiculoCombustible.GLP,
                VehiculoCombustible.fromString("GLP")
        );
    }

    @Test
    void shouldReturnElectricoWhenValueIsElectrico() {
        assertEquals(
                VehiculoCombustible.ELECTRICO,
                VehiculoCombustible.fromString("ELECTRICO")
        );
    }

    @Test
    void shouldReturnHibridoWhenValueIsHibrido() {
        assertEquals(
                VehiculoCombustible.HIBRIDO,
                VehiculoCombustible.fromString("HIBRIDO")
        );
    }

    @Test
    void shouldIgnoreCaseWhenConvertingValue() {
        assertEquals(
                VehiculoCombustible.GASOLINA,
                VehiculoCombustible.fromString("gasolina")
        );
    }

    @Test
    void shouldTrimWhitespaceWhenConvertingValue() {
        assertEquals(
                VehiculoCombustible.DIESEL,
                VehiculoCombustible.fromString("  DIESEL  ")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsInvalid() {
        assertThrows(
                InvalidCombustibleException.class,
                () -> VehiculoCombustible.fromString("HIDROGENO")
        );
    }

    @Test
    void shouldThrowNullPointerExceptionWhenValueIsNull() {
        assertThrows(
                NullPointerException.class,
                () -> VehiculoCombustible.fromString(null)
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsEmpty() {
        assertThrows(
                InvalidCombustibleException.class,
                () -> VehiculoCombustible.fromString("")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueContainsOnlyWhitespace() {
        assertThrows(
                InvalidCombustibleException.class,
                () -> VehiculoCombustible.fromString("   ")
        );
    }
}
