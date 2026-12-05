
package com.rabb.vehicles.infrastructure.security;

import com.rabb.vehicles.domain.enums.UserRole;
import com.rabb.vehicles.domain.exception.DomainException;

import io.javalin.config.JavalinConfig;
import io.javalin.http.ForbiddenResponse;
import io.javalin.http.UnauthorizedResponse;

import io.jsonwebtoken.JwtException;

public final class JwtAuthenticationFilter {

  private static final String BEARER_PREFIX = "Bearer ";
  private static final String VEHICULOS_PATH = "/api/v1/vehiculos";

  private final JwtTokenService jwtTokenService;

  public JwtAuthenticationFilter(JwtTokenService jwtTokenService) {
    this.jwtTokenService = jwtTokenService;
  }

  public void register(JavalinConfig config) {

    config.routes.beforeMatched(ctx -> {

      String path = ctx.path();

      // Las demás rutas son públicas.
      if (!path.equals(VEHICULOS_PATH)
              && !path.startsWith(VEHICULOS_PATH + "/")) {
        return;
      }

      // Obtener token.
      String authorization = ctx.header("Authorization");

      if (authorization == null
              || !authorization.startsWith(BEARER_PREFIX)) {
        throw new UnauthorizedResponse();
      }

      String token = authorization.substring(
              BEARER_PREFIX.length()
      );

      // Validar token.
      JwtPrincipal principal;

      try {
        principal = jwtTokenService.parse(token);

      } catch (JwtException | DomainException |
               IllegalArgumentException exception) {
        throw new UnauthorizedResponse();
      }

      // Consultar permisos.
      boolean isAdmin = principal.role() == UserRole.ADMIN;
      boolean isReadOperation =
              "GET".equals(ctx.method().name());

      // USER solamente puede consultar.
      if (!isAdmin && !isReadOperation) {
        throw new ForbiddenResponse();
      }

      ctx.attribute("jwtPrincipal", principal);
    });
  }
}
