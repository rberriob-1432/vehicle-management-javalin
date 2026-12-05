package com.rabb.vehicles.infrastructure.adapter.persistence.config;
import com.mysql.cj.jdbc.MysqlDataSource;
import javax.sql.DataSource;
public final class MySQLDataSourceFactory {

    private MySQLDataSourceFactory() {
    }

    public static DataSource createFromEnvironment() {

        DatabaseConfig config = new DatabaseConfig(
                requiredEnv("DB_HOST"),
                Integer.parseInt(requiredEnv("DB_PORT")),
                requiredEnv("DB_NAME"),
                requiredEnv("DB_USER"),
                requiredEnv("DB_PASSWORD"),
                requiredEnv("DB_SSL_MODE")
        );

        MysqlDataSource dataSource = new MysqlDataSource();

        dataSource.setURL(config.buildJdbcUrl());
        dataSource.setUser(config.username());
        dataSource.setPassword(config.password());

        return dataSource;
    }

    private static String requiredEnv(String name) {
        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Falta configurar la variable de entorno: " + name
            );
        }

        return value;
    }
}
