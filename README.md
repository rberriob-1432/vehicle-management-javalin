# Vehicle Management API

API REST para la gestión de vehículos y usuarios, desarrollada con **Java 21** y **Javalin 7**. El proyecto implementa autenticación mediante JWT, control de acceso basado en roles, persistencia con MySQL, validación de datos y documentación interactiva de los endpoints.

## Demo en producción

- **API:** https://vehicle-management-javalin.onrender.com
- **Swagger UI:** https://vehicle-management-javalin.onrender.com/swagger
- **Documentación OpenAPI:** https://vehicle-management-javalin.onrender.com/openapi
- **Estado de la API:** https://vehicle-management-javalin.onrender.com/health

## Características principales

- Gestión de vehículos mediante operaciones CRUD.
- Gestión de usuarios mediante operaciones CRUD.
- Autenticación con JSON Web Tokens (JWT).
- Control de acceso basado en roles.
- Cifrado de contraseñas mediante BCrypt.
- Integración con bases de datos MySQL mediante JDBC.
- Validación de solicitudes con Jakarta Validation y Hibernate Validator.
- Manejo centralizado de excepciones.
- Documentación de la API con Swagger y OpenAPI.
- Contenerización con Docker y Docker Compose.
- Colección de Postman para probar los endpoints.

## Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje de programación |
| Javalin 7.3.0 | Framework para API REST |
| Maven | Gestión de dependencias y construcción |
| MySQL | Base de datos relacional |
| JDBC | Conexión con la base de datos |
| JJWT 0.13.0 | Autenticación mediante JWT |
| BCrypt | Cifrado de contraseñas |
| Jakarta Validation | Validación de datos |
| Hibernate Validator | Implementación de validaciones |
| Jackson | Procesamiento de JSON |
| JUnit 5 | Pruebas unitarias |
| Docker | Contenerización |
| Swagger / OpenAPI | Documentación de la API |

## Arquitectura del proyecto

El proyecto utiliza una organización basada en los principios de **Arquitectura Hexagonal (Ports and Adapters)**, separando las responsabilidades del dominio, la aplicación y la infraestructura.

```text
src/main/java/com/rabb/vehicles/
│
├── domain/
│   ├── model/
│   ├── enums/
│   ├── exception/
│   └── valueobject/
│
├── application/
│   ├── port/
│   │   ├── in/
│   │   └── out/
│   └── service/
│
└── infrastructure/
    ├── adapter/
    │   └── persistence/
    ├── entrypoint/
    │   └── rest/
    └── security/
```

### Responsabilidades por capa

- **Domain:** contiene los modelos de negocio, objetos de valor, enumeraciones y excepciones del dominio.
- **Application:** contiene los casos de uso, servicios y puertos que definen las operaciones de la aplicación.
- **Infrastructure:** implementa los adaptadores de persistencia, controladores REST, seguridad JWT e integraciones externas.

## Autenticación y autorización

La API utiliza autenticación mediante JWT (JSON Web Token).

### Inicio de sesión

`POST /api/v1/auth/login`

Solicitud:

```json
{
  "email": "admin@example.com",
  "password": "tu-contraseña"
}
```

Respuesta exitosa:

```json
{
  "accessToken": "tu-token-jwt",
  "tokenType": "Bearer",
  "expiresIn": 900
}
```

El token tiene una duración de **900 segundos (15 minutos)**.

### Roles y permisos

| Rol | Operaciones sobre vehículos | Operaciones sobre usuarios |
|---|---|---|
| ADMIN | CRUD completo | CRUD completo |
| MEMBER | Solo lectura | Sin acceso |
| REVIEWER | Solo lectura | Sin acceso |

Los endpoints protegidos requieren el siguiente encabezado HTTP:

```http
Authorization: Bearer TU_TOKEN_JWT
```

## Endpoints disponibles

### Estado de la API

| Método | Endpoint | Descripción | Acceso |
|---|---|---|---|
| GET | `/health` | Consultar el estado de la API | Público |

### Autenticación

| Método | Endpoint | Descripción | Acceso |
|---|---|---|---|
| POST | `/api/v1/auth/login` | Iniciar sesión | Público |

### Usuarios

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/v1/users` | Crear un usuario |
| GET | `/api/v1/users` | Consultar todos los usuarios |
| GET | `/api/v1/users/{id}` | Consultar un usuario por ID |
| PUT | `/api/v1/users/{id}` | Actualizar un usuario |
| DELETE | `/api/v1/users/{id}` | Eliminar un usuario |

Todos los endpoints de gestión de usuarios requieren autenticación y permisos de administrador (`ADMIN`).

### Vehículos

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/v1/vehiculos` | Registrar un vehículo |
| GET | `/api/v1/vehiculos` | Consultar todos los vehículos |
| GET | `/api/v1/vehiculos/{placa}` | Consultar un vehículo por placa |
| PUT | `/api/v1/vehiculos/{placa}` | Actualizar un vehículo |
| DELETE | `/api/v1/vehiculos/{placa}` | Eliminar un vehículo |

Todos los endpoints de vehículos requieren autenticación. Los usuarios `ADMIN` tienen acceso completo, mientras que `MEMBER` y `REVIEWER` solamente pueden realizar consultas.

## Configuración del entorno

La aplicación necesita las siguientes variables de entorno para conectarse a MySQL y configurar la seguridad:

| Variable | Descripción |
|---|---|
| `DB_HOST` | Dirección del servidor MySQL |
| `DB_PORT` | Puerto del servidor MySQL |
| `DB_NAME` | Nombre de la base de datos |
| `DB_USER` | Usuario de la base de datos |
| `DB