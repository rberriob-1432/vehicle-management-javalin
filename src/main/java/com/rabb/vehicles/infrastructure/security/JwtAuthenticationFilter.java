package com.rabb.vehicles.infrastructure.security;

import com.rabb.vehicles.domain.enums.UserRole;
import com.rabb.vehicles.domain.exception.DomainException;

import io.javalin.config.JavalinConfig;
import io.javalin.http.ForbiddenResponse;
import io.javalin.http.UnauthorizedResponse;

import io.jsonwebtoken.JwtException;

public final class JwtAuthenticationFilter {

  private static final String BEARER_PREFIX = "Bearer ";

  private static final String VEHICULOS_PATH =
          "/api/v1/vehiculos";

  private static final String USERS_PATH =
          "/api/v1/users";

  private final JwtTokenService jwtTokenService;

  public JwtAuthenticationFilter(JwtTokenService jwtTokenService) {
    this.jwtTokenService = jwtTokenService;
  }

  public void register(JavalinConfig config) {

    config.routes.beforeMatched(ctx -> {

      String path = ctx.path();

      boolean isVehiculosRoute =
              path.equals(VEHICULOS_PATH)
                      || path.startsWith(VEHICULOS_PATH + "/");

      boolean isUsersRoute =
              path.equals(USERS_PATH)
                      || path.startsWith(USERS_PATH + "/");

      // Las rutas no protegidas permanecen públicas.
      if (!isVehiculosRoute && !isUsersRoute) {
        return;
      }

      // Obtener token
      String authorization = ctx.header("Authorization");

      if (authorization == null
              || !authorization.startsWith(BEARER_PREFIX)) {
        throw new UnauthorizedResponse();
      }

      String token = authorization.substring(
              BEARER_PREFIX.length()
      );

      // Validar token
      JwtPrincipal principal;

      try {
        principal = jwtTokenService.parse(token);

      } catch (JwtException | DomainException |
               IllegalArgumentException exception) {
        throw new UnauthorizedResponse();
      }

      boolean isAdmin =
              principal.role() == UserRole.ADMIN;

      // Los usuarios son exclusivos de ADMIN.
      if (isUsersRoute && !isAdmin) {
        throw new ForbiddenResponse();
      }

      // Para vehículos, los roles no administrativos
      // solamente pueden realizar operaciones GET.
      if (isVehiculosRoute && !isAdmin) {

        boolean isReadOperation =
                "GET".equals(ctx.method().name());

        if (!isReadOperation) {
          throw new ForbiddenResponse();
        }
      }

      // Guardar principal autenticado en el contexto.
      ctx.attribute("jwtPrincipal", principal);
    });
  }
}
