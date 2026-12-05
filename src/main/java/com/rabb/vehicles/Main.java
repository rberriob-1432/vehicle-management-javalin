
package com.rabb.vehicles;

import com.rabb.vehicles.application.service.CreateUserService;
import com.rabb.vehicles.application.service.CreateVehiculoService;
import com.rabb.vehicles.application.service.DeleteUserService;
import com.rabb.vehicles.application.service.DeleteVehiculoService;
import com.rabb.vehicles.application.service.GetAllUsersService;
import com.rabb.vehicles.application.service.GetAllVehiculosService;
import com.rabb.vehicles.application.service.GetUserByIdService;
import com.rabb.vehicles.application.service.GetVehiculoByPlacaService;
import com.rabb.vehicles.application.service.LoginService;
import com.rabb.vehicles.application.service.UpdateVehiculoService;
import com.rabb.vehicles.application.service.mapper.UpdateUserService;

import com.rabb.vehicles.infrastructure.adapter.persistence.config.MySQLDataSourceFactory;
import com.rabb.vehicles.infrastructure.adapter.persistence.repository.UserRepositoryMySQL;
import com.rabb.vehicles.infrastructure.adapter.persistence.repository.VehiculoRepositoryMySQL;

import com.rabb.vehicles.infrastructure.entrypoint.rest.advice.GlobalExceptionHandler;
import com.rabb.vehicles.infrastructure.entrypoint.rest.controller.AuthRestController;
import com.rabb.vehicles.infrastructure.entrypoint.rest.controller.HealthRestController;
import com.rabb.vehicles.infrastructure.entrypoint.rest.controller.UserRestController;
import com.rabb.vehicles.infrastructure.entrypoint.rest.controller.VehiculoRestController;

import com.rabb.vehicles.infrastructure.security.JwtAuthenticationFilter;
import com.rabb.vehicles.infrastructure.security.JwtProperties;
import com.rabb.vehicles.infrastructure.security.JwtTokenService;

import io.javalin.Javalin;
import io.javalin.openapi.plugin.OpenApiPlugin;
import io.javalin.openapi.plugin.swagger.SwaggerPlugin;

import jakarta.validation.Validation;
import jakarta.validation.Validator;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {

        // Variables de entorno
        String jwtSecret = requiredEnv("JWT_SECRET");

        // Base de datos
        DataSource dataSource =
                MySQLDataSourceFactory.createFromEnvironment();

        verifyDatabaseConnection(dataSource);

        // Seguridad JWT
        JwtTokenService jwtTokenService =
                new JwtTokenService(new JwtProperties(jwtSecret, 900));

        JwtAuthenticationFilter jwtFilter =
                new JwtAuthenticationFilter(jwtTokenService);

        // Validación
        var validatorFactory =
                Validation.buildDefaultValidatorFactory();

        Validator validator = validatorFactory.getValidator();

        // Adaptadores de persistencia
        VehiculoRepositoryMySQL vehiculoRepository =
                new VehiculoRepositoryMySQL(dataSource);

        UserRepositoryMySQL userRepository =
                new UserRepositoryMySQL(dataSource);

        // ==========================================
        // SERVICIOS DE VEHÍCULOS
        // ==========================================

        CreateVehiculoService createVehiculoService =
                new CreateVehiculoService(
                        vehiculoRepository,
                        vehiculoRepository,
                        validator
                );

        UpdateVehiculoService updateVehiculoService =
                new UpdateVehiculoService(
                        vehiculoRepository,
                        vehiculoRepository,
                        validator
                );

        DeleteVehiculoService deleteVehiculoService =
                new DeleteVehiculoService(
                        vehiculoRepository,
                        vehiculoRepository,
                        validator
                );

        GetVehiculoByPlacaService getVehiculoByPlacaService =
                new GetVehiculoByPlacaService(
                        vehiculoRepository,
                        validator
                );

        GetAllVehiculosService getAllVehiculosService =
                new GetAllVehiculosService(vehiculoRepository);

        // ==========================================
        // SERVICIOS DE USUARIOS
        // ==========================================

        CreateUserService createUserService =
                new CreateUserService(
                        userRepository,
                        userRepository,
                        validator
                );

        GetAllUsersService getAllUsersService =
                new GetAllUsersService(userRepository);

        GetUserByIdService getUserByIdService =
                new GetUserByIdService(
                        userRepository,
                        validator
                );

        UpdateUserService updateUserService =
                new UpdateUserService(
                        userRepository,
                        userRepository,
                        userRepository,
                        validator
                );

        DeleteUserService deleteUserService =
                new DeleteUserService(
                        userRepository,
                        userRepository,
                        validator
                );

        // ==========================================
        // AUTENTICACIÓN
        // ==========================================

        LoginService loginService =
                new LoginService(userRepository, validator);

        // ==========================================
        // CONTROLADORES
        // ==========================================

        HealthRestController healthController =
                new HealthRestController(
                        "Vehicle Management",
                        "1.0.0"
                );

        VehiculoRestController vehiculoController =
                new VehiculoRestController(
                        createVehiculoService,
                        updateVehiculoService,
                        deleteVehiculoService,
                        getVehiculoByPlacaService,
                        getAllVehiculosService
                );

        AuthRestController authController =
                new AuthRestController(
                        loginService,
                        jwtTokenService
                );

        UserRestController userController =
                new UserRestController(
                        createUserService,
                        getAllUsersService,
                        getUserByIdService,
                        updateUserService,
                        deleteUserService
                );

        // ==========================================
        // SERVIDOR HTTP
        // ==========================================

        Javalin app = Javalin.create(config -> {

            // OpenAPI
            config.registerPlugin(new OpenApiPlugin(openapi -> {
                openapi.withDefinitionConfiguration((version, builder) -> {
                    builder.withBearerAuth("BearerAuth");
                });
            }));

            // Swagger
            config.registerPlugin(new SwaggerPlugin());

            // Excepciones globales
            GlobalExceptionHandler.register(config);

            // Rutas públicas
            healthController.register(config);
            authController.register(config);

            // Rutas de negocio
            vehiculoController.register(config);
            userController.register(config);

            // Seguridad
            jwtFilter.register(config);
        });

        app.start(8000);

        System.out.println(
                "Vehicle Management API iniciada en http://localhost:8000"
        );

        System.out.println(
                "Swagger UI: http://localhost:8000/swagger"
        );

        System.out.println(
                "OpenAPI JSON: http://localhost:8000/openapi"
        );

        System.out.println(
                "Base de datos MySQL conectada correctamente."
        );
    }

    private static String requiredEnv(String name) {

        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Debes configurar la variable de entorno: " + name
            );
        }

        return value;
    }

    private static void verifyDatabaseConnection(DataSource dataSource) {

        try (Connection connection = dataSource.getConnection()) {

            if (!connection.isValid(5)) {
                throw new IllegalStateException(
                        "La conexión con MySQL no es válida."
                );
            }

            System.out.println(
                    "Conexión con MySQL establecida correctamente."
            );

        } catch (SQLException exception) {

            throw new IllegalStateException(
                    "No fue posible conectar con la base de datos MySQL.",
                    exception
            );
        }
    }
}
