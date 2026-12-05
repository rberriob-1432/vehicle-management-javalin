package com.rabb.vehicles.infrastructure.adapter.persistence.mapper;

import com.rabb.vehicles.domain.enums.VehiculoCategoria;
import com.rabb.vehicles.domain.enums.VehiculoCombustible;
import com.rabb.vehicles.domain.model.VehiculoModel;
import com.rabb.vehicles.domain.valueobject.*;
import com.rabb.vehicles.infrastructure.adapter.persistence.dto.VehiculoPersistenceDto;
import com.rabb.vehicles.infrastructure.adapter.persistence.entity.VehiculoEntity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class VehiculoPersistenceMapper {

    private VehiculoPersistenceMapper() {}

    public static VehiculoPersistenceDto fromModelToDto(VehiculoModel vehiculo) {
        return new VehiculoPersistenceDto(
                vehiculo.getPlaca().value(),
                vehiculo.getMarca().value(),
                vehiculo.getModelo().value(),
                vehiculo.getVersion().value(),
                vehiculo.getColor().value(),
                vehiculo.getNumPuestos().value(),
                vehiculo.getNumPuertas().value(),
                vehiculo.getCombustible().name(),
                vehiculo.getKilometros().value(),
                vehiculo.getCilindraje().value(),
                vehiculo.getCategoria().name()
        );
    }

    public static VehiculoEntity fromResultSetToEntity(ResultSet resultSet)
            throws SQLException {
        return new VehiculoEntity(
                resultSet.getString("placa"),
                resultSet.getString("marca"),
                resultSet.getString("modelo"),
                resultSet.getString("version"),
                resultSet.getString("color"),
                resultSet.getInt("num_puestos"),
                resultSet.getInt("num_puertas"),
                resultSet.getString("combustible"),
                resultSet.getInt("kilometros"),
                resultSet.getInt("cilindraje"),
                resultSet.getString("categoria")
        );
    }

    public static VehiculoModel fromEntityToModel(VehiculoEntity entity) {
        return VehiculoModel.create(
                new VehiculoPlaca(entity.placa()),
                new VehiculoMarca(entity.marca()),
                new VehiculoModelo(entity.modelo()),
                new VehiculoVersion(entity.version()),
                new VehiculoColor(entity.color()),
                new VehiculoNumPuestos(entity.numPuestos()),
                new VehiculoNumPuertas(entity.numPuertas()),
                VehiculoCombustible.fromString(entity.combustible()),
                new VehiculoKilometros(entity.kilometros()),
                new VehiculoCilindraje(entity.cilindraje()),
                VehiculoCategoria.fromString(entity.categoria())
        );
    }

    public static VehiculoModel fromResultSetToModel(ResultSet resultSet)
            throws SQLException {
        return fromEntityToModel(fromResultSetToEntity(resultSet));
    }

    public static List<VehiculoModel> fromResultSetToModelList(ResultSet resultSet)
            throws SQLException {
        List<VehiculoModel> vehiculos = new ArrayList<>();

        while (resultSet.next()) {
            vehiculos.add(fromResultSetToModel(resultSet));
        }

        return vehiculos;
    }
}