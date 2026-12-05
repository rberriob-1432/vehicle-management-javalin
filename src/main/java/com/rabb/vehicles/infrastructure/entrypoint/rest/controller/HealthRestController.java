
package com.rabb.vehicles.infrastructure.entrypoint.rest.controller;

import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response.HealthRestResponse;
import io.javalin.config.JavalinConfig;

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

    config.routes.get(HEALTH_PATH, ctx -> {

      HealthRestResponse response = new HealthRestResponse(
              STATUS_UP,
              applicationName,
              applicationVersion
      );

      ctx.status(200).json(response);
    });
  }
}
