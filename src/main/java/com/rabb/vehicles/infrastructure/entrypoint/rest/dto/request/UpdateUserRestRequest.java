package com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request;
public record UpdateUserRestRequest(
        String name,
        String email,
        String role,
        String status
) {
}