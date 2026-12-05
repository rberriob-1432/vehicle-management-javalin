-- =====================================================
-- VEHICLE MANAGEMENT
-- MySQL 8.4 - Enzonic
-- Database: main
-- =====================================================

USE main;

-- =====================================================
-- ELIMINAR TABLAS ANTERIORES
-- =====================================================

DROP TABLE IF EXISTS vehiculos;
DROP TABLE IF EXISTS users;

-- =====================================================
-- TABLE: users
-- =====================================================

CREATE TABLE users (
                       id VARCHAR(255) NOT NULL,
                       name TEXT NOT NULL,
                       email VARCHAR(254) NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       role VARCHAR(30) NOT NULL,
                       status VARCHAR(30) NOT NULL DEFAULT 'PENDING',

                       CONSTRAINT pk_users
                           PRIMARY KEY (id),

                       CONSTRAINT uk_users_email
                           UNIQUE (email),

                       CONSTRAINT chk_users_role
                           CHECK (role IN (
                                           'ADMIN',
                                           'MEMBER',
                                           'REVIEWER'
                               )),

                       CONSTRAINT chk_users_status
                           CHECK (status IN (
                                             'ACTIVE',
                                             'INACTIVE',
                                             'PENDING',
                                             'BLOCKED'
                               ))
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

-- =====================================================
-- TABLE: vehiculos
-- =====================================================

CREATE TABLE vehiculos (
                           placa VARCHAR(7) NOT NULL,
                           marca TEXT NOT NULL,
                           modelo TEXT NOT NULL,
                           version TEXT NOT NULL,
                           color TEXT NOT NULL,
                           num_puestos INT NOT NULL,
                           num_puertas INT NOT NULL,
                           combustible VARCHAR(30) NOT NULL,
                           kilometros INT NOT NULL,
                           cilindraje INT NOT NULL,
                           categoria VARCHAR(30) NOT NULL,

                           CONSTRAINT pk_vehiculos
                               PRIMARY KEY (placa),

                           CONSTRAINT chk_vehiculos_placa
                               CHECK (
                                   CHAR_LENGTH(placa) BETWEEN 5 AND 7
                                       AND placa REGEXP '^[A-Z0-9]+$'
),

    CONSTRAINT chk_vehiculos_puestos
        CHECK (num_puestos > 0),

    CONSTRAINT chk_vehiculos_puertas
        CHECK (num_puertas >= 0),

    CONSTRAINT chk_vehiculos_kilometros
        CHECK (kilometros >= 0),

    CONSTRAINT chk_vehiculos_cilindraje
        CHECK (cilindraje > 0),

    CONSTRAINT chk_vehiculos_combustible
        CHECK (combustible IN (
            'GASOLINA',
            'DIESEL',
            'GAS_NATURAL',
            'GLP',
            'ELECTRICO',
            'HIBRIDO'
        )),

    CONSTRAINT chk_vehiculos_categoria
        CHECK (categoria IN (
            'AUTOMOVIL',
            'MOTOCICLETA',
            'CAMIONETA',
            'CAMION',
            'BUS',
            'VAN'
        ))
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

-- =====================================================
-- VERIFICACIÓN
-- =====================================================

SHOW TABLES;

DESCRIBE users;

DESCRIBE vehiculos;

SHOW CREATE TABLE users;

SHOW CREATE TABLE vehiculos;