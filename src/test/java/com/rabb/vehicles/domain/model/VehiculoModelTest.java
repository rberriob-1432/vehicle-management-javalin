package com.rabb.vehicles.domain.model;

import com.rabb.vehicles.domain.enums.VehiculoCategoria;
import com.rabb.vehicles.domain.enums.VehiculoCombustible;
import com.rabb.vehicles.domain.valueobject.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoModelTest {

    private VehiculoPlaca placa;
    private VehiculoMarca marca;
    private VehiculoModelo modelo;
    private VehiculoVersion version;
    private VehiculoColor color;
    private VehiculoNumPuestos numPuestos;
    private VehiculoNumPuertas numPuertas;
    private VehiculoCombustible combustible;
    private VehiculoKilometros kilometros;
    private VehiculoCilindraje cilindraje;
    private VehiculoCategoria categoria;

    @BeforeEach
    void setUp() {
        placa = new VehiculoPlaca("ABC123");
        marca = new VehiculoMarca("Toyota");
        modelo = new VehiculoModelo("Corolla");
        version = new VehiculoVersion("XEI");
        color = new VehiculoColor("Negro");
        numPuestos = new VehiculoNumPuestos(5);
        numPuertas = new VehiculoNumPuertas(4);
        combustible = VehiculoCombustible.GASOLINA;
        kilometros = new VehiculoKilometros(15000);
        cilindraje = new VehiculoCilindraje(1600);
        categoria = VehiculoCategoria.AUTOMOVIL;
    }

    @Test
    void shouldCreateVehicleWithAllAttributes() {
        VehiculoModel vehicle = VehiculoModel.create(
                placa,
                marca,
                modelo,
                version,
                color,
                numPuestos,
                numPuertas,
                combustible,
                kilometros,
                cilindraje,
                categoria
        );

        assertNotNull(vehicle);
        assertEquals(placa, vehicle.getPlaca());
        assertEquals(marca, vehicle.getMarca());
        assertEquals(modelo, vehicle.getModelo());
        assertEquals(version, vehicle.getVersion());
        assertEquals(color, vehicle.getColor());
        assertEquals(numPuestos, vehicle.getNumPuestos());
        assertEquals(numPuertas, vehicle.getNumPuertas());
        assertEquals(combustible, vehicle.getCombustible());
        assertEquals(kilometros, vehicle.getKilometros());
        assertEquals(cilindraje, vehicle.getCilindraje());
        assertEquals(categoria, vehicle.getCategoria());
    }

    @Test
    void shouldPreserveVehicleAttributes() {
        VehiculoModel vehicle = VehiculoModel.create(
                placa,
                marca,
                modelo,
                version,
                color,
                numPuestos,
                numPuertas,
                combustible,
                kilometros,
                cilindraje,
                categoria
        );

        assertAll(
                () -> assertEquals(placa, vehicle.getPlaca()),
                () -> assertEquals(marca, vehicle.getMarca()),
                () -> assertEquals(modelo, vehicle.getModelo()),
                () -> assertEquals(version, vehicle.getVersion()),
                () -> assertEquals(color, vehicle.getColor()),
                () -> assertEquals(numPuestos, vehicle.getNumPuestos()),
                () -> assertEquals(numPuertas, vehicle.getNumPuertas()),
                () -> assertEquals(combustible, vehicle.getCombustible()),
                () -> assertEquals(kilometros, vehicle.getKilometros()),
                () -> assertEquals(cilindraje, vehicle.getCilindraje()),
                () -> assertEquals(categoria, vehicle.getCategoria())
        );
    }

    @Test
    void shouldBeEqualWhenAllAttributesAreEqual() {
        VehiculoModel first = VehiculoModel.create(
                placa, marca, modelo, version, color,
                numPuestos, numPuertas, combustible,
                kilometros, cilindraje, categoria
        );

        VehiculoModel second = VehiculoModel.create(
                placa, marca, modelo, version, color,
                numPuestos, numPuertas, combustible,
                kilometros, cilindraje, categoria
        );

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenAttributesAreDifferent() {
        VehiculoModel first = VehiculoModel.create(
                placa, marca, modelo, version, color,
                numPuestos, numPuertas, combustible,
                kilometros, cilindraje, categoria
        );

        VehiculoModel second = VehiculoModel.create(
                new VehiculoPlaca("XYZ789"),
                marca, modelo, version, color,
                numPuestos, numPuertas, combustible,
                kilometros, cilindraje, categoria
        );

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualToNull() {
        VehiculoModel vehicle = VehiculoModel.create(
                placa, marca, modelo, version, color,
                numPuestos, numPuertas, combustible,
                kilometros, cilindraje, categoria
        );

        assertNotEquals(null, vehicle);
    }
}
