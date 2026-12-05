
package com.rabb.vehicles.infrastructure.entrypoint.rest.mapper;

import com.rabb.vehicles.application.service.dto.command.CreateVehiculoCommand;
import com.rabb.vehicles.application.service.dto.command.DeleteVehiculoCommand;
import com.rabb.vehicles.application.service.dto.command.UpdateVehiculoCommand;
import com.rabb.vehicles.application.service.dto.query.GetVehiculoByPlacaQuery;

import com.rabb.vehicles.domain.model.VehiculoModel;

import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.CreateVehiculoRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.UpdateVehiculoRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response.VehiculoRestResponse;

import java.util.List;

public final class VehiculoRestMapper {

    private VehiculoRestMapper() {
    }

    public static CreateVehiculoCommand toCreateCommand(
            final CreateVehiculoRestRequest request) {

        return new CreateVehiculoCommand(
                request.placa(),
                request.marca(),
                request.modelo(),
                request.version(),
                request.color(),
                request.numPuestos(),
                request.numPuertas(),
                request.combustible(),
                request.kilometros(),
                request.cilindraje(),
                request.categoria()
        );
    }

    public static UpdateVehiculoCommand toUpdateCommand(
            final String placa,
            final UpdateVehiculoRestRequest request) {

        return new UpdateVehiculoCommand(
                placa,
                request.marca(),
                request.modelo(),
                request.version(),
                request.color(),
                request.numPuestos(),
                request.numPuertas(),
                request.combustible(),
                request.kilometros(),
                request.cilindraje(),
                request.categoria()
        );
    }

    public static GetVehiculoByPlacaQuery toGetByPlacaQuery(
            final String placa) {

        return new GetVehiculoByPlacaQuery(placa);
    }

    public static DeleteVehiculoCommand toDeleteCommand(
            final String placa) {

        return new DeleteVehiculoCommand(placa);
    }

    public static VehiculoRestResponse toResponse(
            final VehiculoModel vehiculo) {

        return new VehiculoRestResponse(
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

    public static List<VehiculoRestResponse> toResponseList(
            final List<VehiculoModel> vehiculos) {

        return vehiculos.stream()
                .map(VehiculoRestMapper::toResponse)
                .toList();
    }
}
