package com.rabb.vehicles.infrastructure.adapter.persistence.entity;

public record UserEntity(
        String id,
        String name,
        String email,
        String password,
        String role,
        String status
) {
}