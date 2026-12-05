package com.rabb.vehicles.infrastructure.entrypoint.rest.advice;

import com.rabb.vehicles.domain.exception.DomainException;
import com.rabb.vehicles.domain.exception.InvalidCredentialsException;
import com.rabb.vehicles.domain.exception.UserAlreadyExistsException;
import com.rabb.vehicles.domain.exception.UserNotFoundException;
import com.rabb.vehicles.domain.exception.VehiculoAlreadyExistsException;
import com.rabb.vehicles.domain.exception.VehiculoNotFoundException;
import com.rabb.vehicles.infrastructure.adapter.persistence.exception.PersistenceException;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response.ApiErrorResponse;
import io.javalin.config.JavalinConfig;
import jakarta.validation.ConstraintViolationException;

import java.util.stream.Collectors;

public final class GlobalExceptionHandler {

    private GlobalExceptionHandler() {}

    public static void register(JavalinConfig config) {

        // 404 - Usuario no encontrado
        config.routes.exception(UserNotFoundException.class, (e, ctx) ->
                ctx.status(404).json(
                        new ApiErrorResponse(404, e.getMessage())
                )
        );

        // 404 - Vehículo no encontrado
        config.routes.exception(VehiculoNotFoundException.class, (e, ctx) ->
                ctx.status(404).json(
                        new ApiErrorResponse(404, e.getMessage())
                )
        );

        // 409 - Usuario duplicado
        config.routes.exception(UserAlreadyExistsException.class, (e, ctx) ->
                ctx.status(409).json(
                        new ApiErrorResponse(409, e.getMessage())
                )
        );

        // 409 - Vehículo duplicado
        config.routes.exception(VehiculoAlreadyExistsException.class, (e, ctx) ->
                ctx.status(409).json(
                        new ApiErrorResponse(409, e.getMessage())
                )
        );

        // 401 - Credenciales incorrectas
        config.routes.exception(InvalidCredentialsException.class, (e, ctx) ->
                ctx.status(401).json(
                        new ApiErrorResponse(401, e.getMessage())
                )
        );

        // 400 - Errores de validación
        config.routes.exception(ConstraintViolationException.class, (e, ctx) -> {
            String message = e.getConstraintViolations().stream()
                    .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                    .collect(Collectors.joining(", "));

            ctx.status(400).json(
                    new ApiErrorResponse(400, message)
            );
        });

        // 400 - Otras excepciones de dominio
        config.routes.exception(DomainException.class, (e, ctx) ->
                ctx.status(400).json(
                        new ApiErrorResponse(400, e.getMessage())
                )
        );

        // 500 - Error de persistencia
        config.routes.exception(PersistenceException.class, (e, ctx) ->
                ctx.status(500).json(
                        new ApiErrorResponse(500, "Error de persistencia.")
                )
        );

        // 500 - Error inesperado
        config.routes.exception(Exception.class, (e, ctx) ->
                ctx.status(500).json(
                        new ApiErrorResponse(500, "Error interno del servidor.")
                )
        );
    }
}
