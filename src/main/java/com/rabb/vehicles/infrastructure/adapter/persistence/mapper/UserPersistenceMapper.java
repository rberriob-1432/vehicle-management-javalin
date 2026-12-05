package com.rabb.vehicles.infrastructure.adapter.persistence.mapper;

import com.rabb.vehicles.domain.enums.UserRole;
import com.rabb.vehicles.domain.enums.UserStatus;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserEmail;
import com.rabb.vehicles.domain.valueobject.UserId;
import com.rabb.vehicles.domain.valueobject.UserName;
import com.rabb.vehicles.domain.valueobject.UserPassword;
import com.rabb.vehicles.infrastructure.adapter.persistence.entity.UserEntity;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class UserPersistenceMapper {

  private UserPersistenceMapper() {}

  public static UserEntity fromResultSetToEntity(ResultSet resultSet)
          throws SQLException {

    return new UserEntity(
            resultSet.getString("id"),
            resultSet.getString("name"),
            resultSet.getString("email"),
            resultSet.getString("password"),
            resultSet.getString("role"),
            resultSet.getString("status")
    );
  }

  public static UserModel fromEntityToModel(UserEntity entity) {

    return new UserModel(
            new UserId(entity.id()),
            new UserName(entity.name()),
            new UserEmail(entity.email()),
            UserPassword.fromHash(entity.password()),
            UserRole.fromString(entity.role()),
            UserStatus.fromString(entity.status())
    );
  }

  public static UserModel fromResultSetToModel(ResultSet resultSet)
          throws SQLException {

    return fromEntityToModel(fromResultSetToEntity(resultSet));
  }
  public static UserEntity fromModelToEntity(UserModel user) {
    return new UserEntity(
            user.getId().value(),
            user.getName().value(),
            user.getEmail().value(),
            user.getPassword().value(),
            user.getRole().name(),
            user.getStatus().name()
    );
  }
}