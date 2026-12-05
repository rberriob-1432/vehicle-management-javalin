package com.rabb.vehicles.infrastructure.entrypoint.rest.controller;
import com.rabb.vehicles.application.port.in.CreateUserUseCase;
import com.rabb.vehicles.application.port.in.DeleteUserUseCase;
import com.rabb.vehicles.application.port.in.GetAllUsersUseCase;
import com.rabb.vehicles.application.port.in.GetUserByIdUseCase;
import com.rabb.vehicles.application.port.in.UpdateUserUseCase;

import com.rabb.vehicles.application.service.dto.command.CreateUserCommand;
import com.rabb.vehicles.application.service.dto.command.DeleteUserCommand;
import com.rabb.vehicles.application.service.dto.command.UpdateUserCommand;
import com.rabb.vehicles.application.service.dto.query.GetUserByIdQuery;

import com.rabb.vehicles.domain.model.UserModel;

import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.CreateUserRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.UpdateUserRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response.UserRestResponse;
import com.rabb.vehicles.infrastructure.entrypoint.rest.mapper.UserRestMapper;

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

public final class UserRestController {

    private static final String BASE_PATH = "/api/v1/users";

    private final CreateUserUseCase createUserUseCase;
    private final GetAllUsersUseCase getAllUsersUseCase;
    private final GetUserByIdUseCase getUserByIdUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;

    public UserRestController(
            CreateUserUseCase createUserUseCase,
            GetAllUsersUseCase getAllUsersUseCase,
            GetUserByIdUseCase getUserByIdUseCase,
            UpdateUserUseCase updateUserUseCase,
            DeleteUserUseCase deleteUserUseCase) {

        this.createUserUseCase = createUserUseCase;
        this.getAllUsersUseCase = getAllUsersUseCase;
        this.getUserByIdUseCase = getUserByIdUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
    }

    public void register(JavalinConfig config) {
        config.routes.post(BASE_PATH, this::create);
        config.routes.get(BASE_PATH, this::getAll);
        config.routes.get(BASE_PATH + "/{id}", this::getById);
        config.routes.put(BASE_PATH + "/{id}", this::update);
        config.routes.delete(BASE_PATH + "/{id}", this::delete);
    }

    // CREATE

    @OpenApi(
            path = BASE_PATH,
            methods = {HttpMethod.POST},
            summary = "Crear usuario",
            description = "Crea un usuario desde la administración.",
            operationId = "createUser",
            tags = {"Usuarios"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            requestBody = @OpenApiRequestBody(
                    required = true,
                    content = {
                            @OpenApiContent(from = CreateUserRestRequest.class)
                    }
            ),
            responses = {
                    @OpenApiResponse(
                            status = "201",
                            description = "Usuario creado",
                            content = {
                                    @OpenApiContent(from = UserRestResponse.class)
                            }
                    ),
                    @OpenApiResponse(status = "400", description = "Datos inválidos"),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "403", description = "Acceso denegado"),
                    @OpenApiResponse(status = "409", description = "El usuario ya existe")
            }
    )
    public void create(Context ctx) {
        CreateUserRestRequest request =
                ctx.bodyAsClass(CreateUserRestRequest.class);

        CreateUserCommand command =
                UserRestMapper.toCreateCommand(request);

        UserModel user = createUserUseCase.execute(command);

        ctx.status(201).json(UserRestMapper.toResponse(user));
    }

    // GET ALL

    @OpenApi(
            path = BASE_PATH,
            methods = {HttpMethod.GET},
            summary = "Consultar usuarios",
            description = "Obtiene todos los usuarios registrados.",
            operationId = "getAllUsers",
            tags = {"Usuarios"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            responses = {
                    @OpenApiResponse(
                            status = "200",
                            description = "Listado de usuarios",
                            content = {
                                    @OpenApiContent(from = UserRestResponse[].class)
                            }
                    ),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "403", description = "Acceso denegado")
            }
    )
    public void getAll(Context ctx) {
        List<UserRestResponse> response =
                UserRestMapper.toResponseList(
                        getAllUsersUseCase.execute()
                );

        ctx.status(200).json(response);
    }

    // GET BY ID

    @OpenApi(
            path = BASE_PATH + "/{id}",
            methods = {HttpMethod.GET},
            summary = "Consultar usuario por ID",
            description = "Obtiene un usuario mediante su identificador.",
            operationId = "getUserById",
            tags = {"Usuarios"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            pathParams = {
                    @OpenApiParam(
                            name = "id",
                            type = String.class,
                            required = true,
                            description = "Identificador del usuario"
                    )
            },
            responses = {
                    @OpenApiResponse(
                            status = "200",
                            description = "Usuario encontrado",
                            content = {
                                    @OpenApiContent(from = UserRestResponse.class)
                            }
                    ),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "403", description = "Acceso denegado"),
                    @OpenApiResponse(status = "404", description = "Usuario no encontrado")
            }
    )
    public void getById(Context ctx) {
        String id = ctx.pathParam("id");

        GetUserByIdQuery query = UserRestMapper.toGetByIdQuery(id);

        UserModel user = getUserByIdUseCase.execute(query);

        ctx.status(200).json(UserRestMapper.toResponse(user));
    }

    // UPDATE

    @OpenApi(
            path = BASE_PATH + "/{id}",
            methods = {HttpMethod.PUT},
            summary = "Actualizar usuario",
            description = "Actualiza los datos de un usuario.",
            operationId = "updateUser",
            tags = {"Usuarios"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            pathParams = {
                    @OpenApiParam(
                            name = "id",
                            type = String.class,
                            required = true,
                            description = "Identificador del usuario"
                    )
            },
            requestBody = @OpenApiRequestBody(
                    required = true,
                    content = {
                            @OpenApiContent(from = UpdateUserRestRequest.class)
                    }
            ),
            responses = {
                    @OpenApiResponse(
                            status = "200",
                            description = "Usuario actualizado",
                            content = {
                                    @OpenApiContent(from = UserRestResponse.class)
                            }
                    ),
                    @OpenApiResponse(status = "400", description = "Datos inválidos"),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "403", description = "Acceso denegado"),
                    @OpenApiResponse(status = "404", description = "Usuario no encontrado")
            }
    )
    public void update(Context ctx) {
        String id = ctx.pathParam("id");

        UpdateUserRestRequest request =
                ctx.bodyAsClass(UpdateUserRestRequest.class);

        UpdateUserCommand command =
                UserRestMapper.toUpdateCommand(id, request);

        UserModel user = updateUserUseCase.execute(command);

        ctx.status(200).json(UserRestMapper.toResponse(user));
    }

    // DELETE

    @OpenApi(
            path = BASE_PATH + "/{id}",
            methods = {HttpMethod.DELETE},
            summary = "Eliminar usuario",
            description = "Elimina un usuario mediante su identificador.",
            operationId = "deleteUser",
            tags = {"Usuarios"},
            security = {@OpenApiSecurity(name = "BearerAuth")},
            pathParams = {
                    @OpenApiParam(
                            name = "id",
                            type = String.class,
                            required = true,
                            description = "Identificador del usuario"
                    )
            },
            responses = {
                    @OpenApiResponse(
                            status = "204",
                            description = "Usuario eliminado"
                    ),
                    @OpenApiResponse(status = "401", description = "No autenticado"),
                    @OpenApiResponse(status = "403", description = "Acceso denegado"),
                    @OpenApiResponse(status = "404", description = "Usuario no encontrado")
            }
    )
    public void delete(Context ctx) {
        String id = ctx.pathParam("id");

        DeleteUserCommand command = UserRestMapper.toDeleteCommand(id);

        deleteUserUseCase.execute(command);

        ctx.status(204);
    }
}
