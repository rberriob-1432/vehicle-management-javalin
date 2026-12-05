package com.rabb.vehicles.infrastructure.security;

import com.rabb.vehicles.domain.enums.UserRole;

public record JwtPrincipal(String userId, UserRole role) {}
