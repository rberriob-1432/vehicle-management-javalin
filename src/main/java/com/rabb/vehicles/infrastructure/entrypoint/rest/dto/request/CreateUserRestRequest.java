package com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request;
public record CreateUserRestRequest(
        String name,
        String email,
        String password,
        String role
) {
}