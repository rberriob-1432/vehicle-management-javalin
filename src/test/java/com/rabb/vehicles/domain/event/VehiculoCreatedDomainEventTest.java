package com.rabb.vehicles.domain.event;

import static org.junit.jupiter.api.Assertions.*;

import com.rabb.vehicles.domain.model.VehiculoModel;
import com.rabb.vehicles.domain.valueobject.*;
import com.rabb.vehicles.domain.enums.VehiculoCategoria;
import com.rabb.vehicles.domain.enums.VehiculoCombustible;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VehiculoCreatedDomainEventTest {

    private VehiculoModel vehiculo;

    @BeforeEach
    void setUp() {
        vehiculo = VehiculoModel.create(
                new VehiculoPlaca("ABC123"),
                new VehiculoMarca("Toyota"),
                new VehiculoModelo("Corolla"),
                new VehiculoVersion("SE"),
                new VehiculoColor("Blanco"),
                new VehiculoNumPuestos(5),
                new VehiculoNumPuertas(4),
                VehiculoCombustible.GASOLINA,
                new VehiculoKilometros(15000),
                new VehiculoCilindraje(1800),
                VehiculoCategoria.AUTOMOVIL
        );
    }

    @Test
    void shouldCreateEventWithCorrectName() {
        VehiculoCreatedDomainEvent event =
                new VehiculoCreatedDomainEvent(vehiculo);

        assertEquals("vehiculo.created", event.getEventName());
    }

    @Test
    void shouldContainVehicle() {
        VehiculoCreatedDomainEvent event =
                new VehiculoCreatedDomainEvent(vehiculo);

        assertEquals(vehiculo, event.getVehiculo());
    }

    @Test
    void shouldGenerateCorrectPayload() {
        VehiculoCreatedDomainEvent event =
                new VehiculoCreatedDomainEvent(vehiculo);

        Map<String, String> expected = Map.ofEntries(
                Map.entry("placa", "ABC123"),
                Map.entry("marca", "Toyota"),
                Map.entry("modelo", "Corolla"),
                Map.entry("version", "SE"),
                Map.entry("color", "Blanco"),
                Map.entry("numPuestos", "5"),
                Map.entry("numPuertas", "4"),
                Map.entry("combustible", "GASOLINA"),
                Map.entry("kilometros", "15000"),
                Map.entry("cilindraje", "1800"),
                Map.entry("categoria", "AUTOMOVIL")
        );

        assertEquals(expected, event.payload());
    }

    @Test
    void shouldHaveOccurrenceDate() {
        VehiculoCreatedDomainEvent event =
                new VehiculoCreatedDomainEvent(vehiculo);

        assertNotNull(event.getOccurredOn());
    }
}
