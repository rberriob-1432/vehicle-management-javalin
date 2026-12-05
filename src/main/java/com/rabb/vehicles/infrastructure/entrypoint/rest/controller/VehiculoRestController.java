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
import io.javalin.http.Context;

import io.javalin.openapi.HttpMethod;
import io.javalin.openapi.OpenApi;
import io.javalin.openapi.OpenApiContent;
import io.javalin.openapi.OpenApiParam;
import io.javalin.openapi.OpenApiRequestBody;
import io.javalin.openapi.OpenApiResponse;
import io.javalin.openapi.OpenApiSecurity;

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

        config.routes.post(BASE_PATH, this::create);
        config.routes.get(BASE_PATH, this::getAll);
        config.routes.get(BASE_PATH + "/{placa}", this::getByPlaca);
        config.routes.put(BASE_PATH + "/{placa}", this::update);
        config.routes.delete(BASE_PATH + "/{placa}", this::delete);
    }

    // CREATE

    @OpenApi(
            path = BASE_PATH,
            methods = {HttpMethod.POST},
            summary = "Registrar vehículo",
            description = "Registra un nuevo vehículo en el sistema.",
            operationId = "createVehiculo",
            tags = {"Vehículos"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            requestBody = @OpenApiRequestBody(
                    required = true,
                    content = {
                            @OpenApiContent(from = CreateVehiculoRestRequest.class)
                    }
            ),
            responses = {
                    @OpenApiResponse(
                            status = "201",
                            description = "Vehículo registrado correctamente",
                            content = {
                                    @OpenApiContent(from = VehiculoRestResponse.class)
                            }
                    ),
                    @OpenApiResponse(status = "400", description = "Datos inválidos"),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "409", description = "El vehículo ya existe")
            }
    )
    public void create(Context ctx) {

        CreateVehiculoRestRequest request =
                ctx.bodyAsClass(CreateVehiculoRestRequest.class);

        CreateVehiculoCommand command =
                VehiculoRestMapper.toCreateCommand(request);

        VehiculoModel vehiculo =
                createVehiculoUseCase.execute(command);

        ctx.status(201).json(
                VehiculoRestMapper.toResponse(vehiculo)
        );
    }

    // GET ALL

    @OpenApi(
            path = BASE_PATH,
            methods = {HttpMethod.GET},
            summary = "Consultar vehículos",
            description = "Obtiene todos los vehículos registrados.",
            operationId = "getAllVehiculos",
            tags = {"Vehículos"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            responses = {
                    @OpenApiResponse(
                            status = "200",
                            description = "Listado de vehículos",
                            content = {
                                    @OpenApiContent(from = VehiculoRestResponse[].class)
                            }
                    ),
                    @OpenApiResponse(status = "401", description = "No autenticado")
            }
    )
    public void getAll(Context ctx) {

        List<VehiculoRestResponse> response =
                VehiculoRestMapper.toResponseList(
                        getAllVehiculosUseCase.execute()
                );

        ctx.status(200).json(response);
    }

    // GET BY PLACA

    @OpenApi(
            path = BASE_PATH + "/{placa}",
            methods = {HttpMethod.GET},
            summary = "Consultar vehículo por placa",
            description = "Obtiene los datos de un vehículo mediante su placa.",
            operationId = "getVehiculoByPlaca",
            tags = {"Vehículos"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            pathParams = {
                    @OpenApiParam(
                            name = "placa",
                            type = String.class,
                            required = true,
                            description = "Placa del vehículo"
                    )
            },
            responses = {
                    @OpenApiResponse(
                            status = "200",
                            description = "Vehículo encontrado",
                            content = {
                                    @OpenApiContent(from = VehiculoRestResponse.class)
                            }
                    ),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "404", description = "Vehículo no encontrado")
            }
    )
    public void getByPlaca(Context ctx) {

        String placa = ctx.pathParam("placa");

        GetVehiculoByPlacaQuery query =
                VehiculoRestMapper.toGetByPlacaQuery(placa);

        VehiculoModel vehiculo =
                getVehiculoByPlacaUseCase.execute(query);

        ctx.status(200).json(
                VehiculoRestMapper.toResponse(vehiculo)
        );
    }

    // UPDATE

    @OpenApi(
            path = BASE_PATH + "/{placa}",
            methods = {HttpMethod.PUT},
            summary = "Actualizar vehículo",
            description = "Actualiza los datos de un vehículo identificado por su placa.",
            operationId = "updateVehiculo",
            tags = {"Vehículos"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            pathParams = {
                    @OpenApiParam(
                            name = "placa",
                            type = String.class,
                            required = true,
                            description = "Placa del vehículo que se actualizará"
                    )
            },
            requestBody = @OpenApiRequestBody(
                    required = true,
                    content = {
                            @OpenApiContent(from = UpdateVehiculoRestRequest.class)
                    }
            ),
            responses = {
                    @OpenApiResponse(
                            status = "200",
                            description = "Vehículo actualizado correctamente",
                            content = {
                                    @OpenApiContent(from = VehiculoRestResponse.class)
                            }
                    ),
                    @OpenApiResponse(status = "400", description = "Datos inválidos"),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "404", description = "Vehículo no encontrado")
            }
    )
    public void update(Context ctx) {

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
    }

    // DELETE

    @OpenApi(
            path = BASE_PATH + "/{placa}",
            methods = {HttpMethod.DELETE},
            summary = "Eliminar vehículo",
            description = "Elimina un vehículo identificado por su placa.",
            operationId = "deleteVehiculo",
            tags = {"Vehículos"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            pathParams = {
                    @OpenApiParam(
                            name = "placa",
                            type = String.class,
                            required = true,
                            description = "Placa del vehículo que se eliminará"
                    )
            },
            responses = {
                    @OpenApiResponse(
                            status = "204",
                            description = "Vehículo eliminado correctamente"
                    ),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "404", description = "Vehículo no encontrado")
            }
    )
    public void delete(Context ctx) {

        String placa = ctx.pathParam("placa");

        DeleteVehiculoCommand command =
                VehiculoRestMapper.toDeleteCommand(placa);

        deleteVehiculoUseCase.execute(command);

        ctx.status(204);
    }
}
