
package com.rabb.vehicles.infrastructure.security;

import com.rabb.vehicles.domain.enums.UserRole;
import com.rabb.vehicles.domain.model.UserModel;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

import java.time.Clock;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;

public final class JwtTokenService {

  private static final String ROLE_CLAIM = "role";

  private final SecretKey signingKey;
  private final long expirationSeconds;
  private final Clock clock;

  public JwtTokenService(JwtProperties properties) {
    this(properties, Clock.systemUTC());
  }

  JwtTokenService(JwtProperties properties, Clock clock) {

    this.signingKey = Keys.hmacShaKeyFor(
            Base64.getDecoder().decode(properties.secret())
    );

    this.expirationSeconds = properties.expirationSeconds();
    this.clock = clock;
  }

  public String generate(UserModel user) {

    Instant issuedAt = clock.instant();
    Instant expiration = issuedAt.plusSeconds(expirationSeconds);

    return Jwts.builder()
            .subject(user.getId().value())
            .claim(ROLE_CLAIM, user.getRole().name())
            .issuedAt(Date.from(issuedAt))
            .expiration(Date.from(expiration))
            .signWith(signingKey)
            .compact();
  }

  public JwtPrincipal parse(String token) {

    Claims claims = Jwts.parser()
            .verifyWith(signingKey)
            .clock(() -> Date.from(clock.instant()))
            .build()
            .parseSignedClaims(token)
            .getPayload();

    return new JwtPrincipal(
            claims.getSubject(),
            UserRole.fromString(
                    claims.get(ROLE_CLAIM, String.class)
            )
    );
  }

  public long expirationSeconds() {
    return expirationSeconds;
  }
}
