
package com.rabb.vehicles;

import com.rabb.vehicles.application.service.*;
import com.rabb.vehicles.infrastructure.adapter.persistence.config.MySQLDataSourceFactory;
import com.rabb.vehicles.infrastructure.adapter.persistence.repository.UserRepositoryMySQL;
import com.rabb.vehicles.infrastructure.adapter.persistence.repository.VehiculoRepositoryMySQL;
import com.rabb.vehicles.infrastructure.entrypoint.rest.advice.GlobalExceptionHandler;
import com.rabb.vehicles.infrastructure.entrypoint.rest.controller.*;
import com.rabb.vehicles.infrastructure.security.*;

import io.javalin.Javalin;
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
        DataSource dataSource = MySQLDataSourceFactory.createFromEnvironment();

        // Verificar conexión antes de iniciar la API
        verifyDatabaseConnection(dataSource);

        // Seguridad
        JwtTokenService jwtTokenService =
                new JwtTokenService(new JwtProperties(jwtSecret, 900));

        JwtAuthenticationFilter jwtFilter =
                new JwtAuthenticationFilter(jwtTokenService);

        // Validación
        var validatorFactory = Validation.buildDefaultValidatorFactory();
        Validator validator = validatorFactory.getValidator();

        // Adaptadores de persistencia MySQL
        VehiculoRepositoryMySQL vehiculoRepository =
                new VehiculoRepositoryMySQL(dataSource);

        UserRepositoryMySQL userRepository =
                new UserRepositoryMySQL(dataSource);

        // Servicios de vehículos
        CreateVehiculoService createService =
                new CreateVehiculoService(
                        vehiculoRepository,
                        vehiculoRepository,
                        validator
                );

        UpdateVehiculoService updateService =
                new UpdateVehiculoService(
                        vehiculoRepository,
                        vehiculoRepository,
                        validator
                );

        DeleteVehiculoService deleteService =
                new DeleteVehiculoService(
                        vehiculoRepository,
                        vehiculoRepository,
                        validator
                );

        GetVehiculoByPlacaService getByPlacaService =
                new GetVehiculoByPlacaService(
                        vehiculoRepository,
                        validator
                );

        GetAllVehiculosService getAllService =
                new GetAllVehiculosService(vehiculoRepository);

        // Servicio de autenticación
        LoginService loginService =
                new LoginService(userRepository, validator);

        // Controladores
        HealthRestController healthController =
                new HealthRestController("Vehicle Management", "1.0.0");

        VehiculoRestController vehiculoController =
                new VehiculoRestController(
                        createService,
                        updateService,
                        deleteService,
                        getByPlacaService,
                        getAllService
                );

        AuthRestController authController =
                new AuthRestController(loginService, jwtTokenService);

        // Servidor HTTP
        Javalin app = Javalin.create(config -> {
            GlobalExceptionHandler.register(config);
            healthController.register(config);
            authController.register(config);
            vehiculoController.register(config);
            jwtFilter.register(config);
        });

        app.start(8000);

        System.out.println("Vehicle Management API iniciada en http://localhost:8000");
        System.out.println("Base de datos MySQL conectada correctamente.");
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

            System.out.println("Conexión con MySQL establecida correctamente.");

        } catch (SQLException exception) {
            throw new IllegalStateException(
                    "No fue posible conectar con la base de datos MySQL.",
                    exception
            );
        }
    }
}
