package com.rabb.vehicles.domain.enums;

import com.rabb.vehicles.domain.exception.InvalidUserRoleException;

public enum UserRole {
  ADMIN,
  MEMBER,
  REVIEWER;

  public static UserRole fromString(final String value) {
    for (final UserRole role : values()) {
      if (role.name().equalsIgnoreCase(value)) {
        return role;
      }
    }
    throw InvalidUserRoleException.becauseValueIsInvalid(value);
  }
}
