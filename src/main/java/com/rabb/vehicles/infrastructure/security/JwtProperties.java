
package com.rabb.vehicles.infrastructure.security;

public record JwtProperties(
        String secret,
        long expirationSeconds
) {
}
