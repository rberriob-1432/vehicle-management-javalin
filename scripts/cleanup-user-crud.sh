#!/bin/bash
set -euo pipefail

BASE="src/main/java/com/rabb/vehicles"

if [[ ! -d "$BASE" ]]; then
    echo "ERROR: Ejecuta desde la raíz del proyecto."
    exit 1
fi

echo "Creando respaldo..."
mkdir -p backup-cleanup
cp -r "$BASE" backup-cleanup/vehicles

echo "Eliminando CRUD de usuarios..."

rm -f "$BASE"/application/port/in/{CreateUserUseCase,DeleteUserUseCase,GetAllUsersUseCase,GetUserByIdUseCase,UpdateUserUseCase}.java

rm -f "$BASE"/application/port/out/{DeleteUserPort,GetAllUsersPort,GetUserByIdPort,SaveUserPort,UpdateUserPort}.java

rm -f "$BASE"/application/service/{CreateUserService,DeleteUserService,GetAllUsersService,GetUserByIdService,UpdateUserService}.java

rm -f "$BASE"/application/service/dto/command/{CreateUserCommand,DeleteUserCommand,UpdateUserCommand}.java

rm -f "$BASE"/application/service/dto/query/GetUserByIdQuery.java

echo "Eliminando controladores y DTOs REST de CRUD de usuarios..."

rm -f "$BASE"/infrastructure/entrypoint/rest/controller/UserRestController.java
rm -f "$BASE"/infrastructure/entrypoint/rest/controller/UserRestControllerDocs.java
rm -f "$BASE"/infrastructure/entrypoint/rest/dto/request/{CreateUserRestRequest,UpdateUserRestRequest}.java
rm -f "$BASE"/infrastructure/entrypoint/rest/dto/response/UserRestResponse.java
rm -f "$BASE"/infrastructure/entrypoint/rest/mapper/UserRestMapper.java

echo "Eliminando interfaz de escritorio..."

rm -rf "$BASE"/infrastructure/entrypoint/desktop

echo "Eliminando notificaciones por correo..."

rm -rf "$BASE"/infrastructure/adapter/email
rm -f "$BASE"/infrastructure/config/{AsyncNotificationConfig,SmtpSpringConfig}.java
rm -f "$BASE"/application/port/out/EmailSenderPort.java
rm -f "$BASE"/application/service/EmailNotificationService.java
rm -f "$BASE"/domain/model/EmailDestinationModel.java
rm -f "$BASE"/domain/exception/EmailSenderException.java

echo
echo "LIMPIEZA TERMINADA."
echo "Respaldo disponible en backup-cleanup/"
echo
echo "IMPORTANTE: No se eliminaron LoginService, UserModel, UserEntity,"
echo "UserRepositoryMySQL, UserPassword, UserRole ni los componentes JWT."
echo "Esos elementos se conservan para implementar autenticación."