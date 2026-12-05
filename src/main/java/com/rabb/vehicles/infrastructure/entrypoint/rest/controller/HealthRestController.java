package com.rabb.vehicles.infrastructure.entrypoint.rest.controller;

import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response.HealthRestResponse;

import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

import io.javalin.openapi.HttpMethod;
import io.javalin.openapi.OpenApi;
import io.javalin.openapi.OpenApiContent;
import io.javalin.openapi.OpenApiResponse;

public final class HealthRestController {

  private static final String HEALTH_PATH = "/health";
  private static final String STATUS_UP = "UP";

  private final String applicationName;
  private final String applicationVersion;

  public HealthRestController(
          String applicationName,
          String applicationVersion) {

    this.applicationName = applicationName;
    this.applicationVersion = applicationVersion;
  }

  public void register(JavalinConfig config) {
    config.routes.get(HEALTH_PATH, this::health);
  }

  @OpenApi(
          path = HEALTH_PATH,
          methods = {HttpMethod.GET},
          summary = "Consultar estado de la API",
          description = "Verifica que la aplicación se encuentre disponible.",
          operationId = "healthCheck",
          tags = {"Health"},
          responses = {
                  @OpenApiResponse(
                          status = "200",
                          description = "Aplicación disponible",
                          content = {
                                  @OpenApiContent(from = HealthRestResponse.class)
                          }
                  )
          }
  )
  public void health(Context ctx) {

    HealthRestResponse response = new HealthRestResponse(
            STATUS_UP,
            applicationName,
            applicationVersion
    );

    ctx.status(200).json(response);
  }
}
