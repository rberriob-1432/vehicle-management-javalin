
package com.rabb.vehicles.infrastructure.entrypoint.rest.controller;

import com.rabb.vehicles.application.port.in.LoginUseCase;
import com.rabb.vehicles.application.service.dto.command.LoginCommand;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.LoginRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response.LoginRestResponse;
import com.rabb.vehicles.infrastructure.security.JwtTokenService;

import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

import io.javalin.openapi.HttpMethod;
import io.javalin.openapi.OpenApi;
import io.javalin.openapi.OpenApiContent;
import io.javalin.openapi.OpenApiRequestBody;
import io.javalin.openapi.OpenApiResponse;

public final class AuthRestController {

  private static final String BEARER_TOKEN_TYPE = "Bearer";
  private static final String LOGIN_PATH = "/api/v1/auth/login";

  private final LoginUseCase loginUseCase;
  private final JwtTokenService jwtTokenService;

  public AuthRestController(
          LoginUseCase loginUseCase,
          JwtTokenService jwtTokenService) {

    this.loginUseCase = loginUseCase;
    this.jwtTokenService = jwtTokenService;
  }

  public void register(JavalinConfig config) {
    config.routes.post(LOGIN_PATH, this::login);
  }

  @OpenApi(
          path = LOGIN_PATH,
          methods = {HttpMethod.POST},
          summary = "Iniciar sesión",
          description = "Autentica un usuario mediante correo electrónico y contraseña. Devuelve un token JWT.",
          operationId = "login",
          tags = {"Autenticación"},
          requestBody = @OpenApiRequestBody(
                  required = true,
                  content = {
                          @OpenApiContent(from = LoginRestRequest.class)
                  }
          ),
          responses = {
                  @OpenApiResponse(
                          status = "200",
                          description = "Autenticación exitosa",
                          content = {
                                  @OpenApiContent(from = LoginRestResponse.class)
                          }
                  ),
                  @OpenApiResponse(
                          status = "400",
                          description = "Solicitud inválida"
                  ),
                  @OpenApiResponse(
                          status = "401",
                          description = "Credenciales incorrectas"
                  )
          }
  )
  public void login(Context ctx) {

    LoginRestRequest request =
            ctx.bodyAsClass(LoginRestRequest.class);

    UserModel user = loginUseCase.execute(
            new LoginCommand(
                    request.email(),
                    request.password()
            )
    );

    LoginRestResponse response = new LoginRestResponse(
            jwtTokenService.generate(user),
            BEARER_TOKEN_TYPE,
            jwtTokenService.expirationSeconds()
    );

    ctx.status(200).json(response);
  }
}
