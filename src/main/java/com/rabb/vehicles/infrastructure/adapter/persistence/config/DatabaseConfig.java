
package com.rabb.vehicles.infrastructure.adapter.persistence.config;

public record DatabaseConfig(
        String host,
        int port,
        String databaseName,
        String username,
        String password,
        String sslMode
) {

  private static final String URL_TEMPLATE =
          "jdbc:mysql://%s:%d/%s?sslMode=%s&serverTimezone=UTC";

  public String buildJdbcUrl() {
    return String.format(
            URL_TEMPLATE,
            host,
            port,
            databaseName,
            sslMode
    );
  }
}
