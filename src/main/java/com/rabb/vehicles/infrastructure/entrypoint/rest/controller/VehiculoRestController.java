
package com.rabb.vehicles.infrastructure.entrypoint.rest.controller;

import com.rabb.vehicles.application.port.in.CreateVehiculoUseCase;
import com.rabb.vehicles.application.port.in.DeleteVehiculoUseCase;
import com.rabb.vehicles.application.port.in.GetAllVehiculosUseCase;
import com.rabb.vehicles.application.port.in.GetVehiculoByPlacaUseCase;
import com.rabb.vehicles.application.port.in.UpdateVehiculoUseCase;

import com.rabb.vehicles.application.service.dto.command.CreateVehiculoCommand;
import com.rabb.vehicles.application.service.dto.command.DeleteVehiculoCommand;
import com.rabb.vehicles.application.service.dto.command.UpdateVehiculoCommand;
import com.rabb.vehicles.application.service.dto.query.GetVehiculoByPlacaQuery;

import com.rabb.vehicles.domain.model.VehiculoModel;

import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.CreateVehiculoRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.UpdateVehiculoRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response.VehiculoRestResponse;
import com.rabb.vehicles.infrastructure.entrypoint.rest.mapper.VehiculoRestMapper;

import io.javalin.config.JavalinConfig;

import java.util.List;

public final class VehiculoRestController {

    private static final String BASE_PATH = "/api/v1/vehiculos";

    private final CreateVehiculoUseCase createVehiculoUseCase;
    private final UpdateVehiculoUseCase updateVehiculoUseCase;
    private final DeleteVehiculoUseCase deleteVehiculoUseCase;
    private final GetVehiculoByPlacaUseCase getVehiculoByPlacaUseCase;
    private final GetAllVehiculosUseCase getAllVehiculosUseCase;

    public VehiculoRestController(
            CreateVehiculoUseCase createVehiculoUseCase,
            UpdateVehiculoUseCase updateVehiculoUseCase,
            DeleteVehiculoUseCase deleteVehiculoUseCase,
            GetVehiculoByPlacaUseCase getVehiculoByPlacaUseCase,
            GetAllVehiculosUseCase getAllVehiculosUseCase) {

        this.createVehiculoUseCase = createVehiculoUseCase;
        this.updateVehiculoUseCase = updateVehiculoUseCase;
        this.deleteVehiculoUseCase = deleteVehiculoUseCase;
        this.getVehiculoByPlacaUseCase = getVehiculoByPlacaUseCase;
        this.getAllVehiculosUseCase = getAllVehiculosUseCase;
    }

    public void register(JavalinConfig config) {

        // CREATE
        config.routes.post(BASE_PATH, ctx -> {
            CreateVehiculoRestRequest request =
                    ctx.bodyAsClass(CreateVehiculoRestRequest.class);

            CreateVehiculoCommand command =
                    VehiculoRestMapper.toCreateCommand(request);

            VehiculoModel vehiculo =
                    createVehiculoUseCase.execute(command);

            ctx.status(201).json(
                    VehiculoRestMapper.toResponse(vehiculo)
            );
        });

        // GET ALL
        config.routes.get(BASE_PATH, ctx -> {
            List<VehiculoRestResponse> response =
                    VehiculoRestMapper.toResponseList(
                            getAllVehiculosUseCase.execute()
                    );

            ctx.status(200).json(response);
        });

        // GET BY PLACA
        config.routes.get(BASE_PATH + "/{placa}", ctx -> {
            String placa = ctx.pathParam("placa");

            GetVehiculoByPlacaQuery query =
                    VehiculoRestMapper.toGetByPlacaQuery(placa);

            VehiculoModel vehiculo =
                    getVehiculoByPlacaUseCase.execute(query);

            ctx.status(200).json(
                    VehiculoRestMapper.toResponse(vehiculo)
            );
        });

        // UPDATE
        config.routes.put(BASE_PATH + "/{placa}", ctx -> {
            String placa = ctx.pathParam("placa");

            UpdateVehiculoRestRequest request =
                    ctx.bodyAsClass(UpdateVehiculoRestRequest.class);

            UpdateVehiculoCommand command =
                    VehiculoRestMapper.toUpdateCommand(placa, request);

            VehiculoModel vehiculo =
                    updateVehiculoUseCase.execute(command);

            ctx.status(200).json(
                    VehiculoRestMapper.toResponse(vehiculo)
            );
        });

        // DELETE
        config.routes.delete(BASE_PATH + "/{placa}", ctx -> {
            String placa = ctx.pathParam("placa");

            DeleteVehiculoCommand command =
                    VehiculoRestMapper.toDeleteCommand(placa);

            deleteVehiculoUseCase.execute(command);

            ctx.status(204);
        });
    }
}
