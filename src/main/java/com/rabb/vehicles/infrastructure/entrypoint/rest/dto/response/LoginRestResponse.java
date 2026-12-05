package com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response;

public record LoginRestResponse(
    String accessToken,
    String tokenType,
    long expiresIn) {}
