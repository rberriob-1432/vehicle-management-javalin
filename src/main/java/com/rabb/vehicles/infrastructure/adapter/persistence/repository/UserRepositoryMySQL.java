package com.rabb.vehicles.infrastructure.adapter.persistence.repository;

import com.rabb.vehicles.application.port.out.GetUserByEmailPort;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserEmail;
import com.rabb.vehicles.infrastructure.adapter.persistence.exception.PersistenceException;
import com.rabb.vehicles.infrastructure.adapter.persistence.mapper.UserPersistenceMapper;
import lombok.RequiredArgsConstructor;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

@RequiredArgsConstructor
public class UserRepositoryMySQL implements GetUserByEmailPort {

  private static final String SQL_SELECT_BY_EMAIL =
          "SELECT id, name, email, password, role, status " +
                  "FROM users WHERE email = ? LIMIT 1";

  private final DataSource dataSource;

  @Override
  public Optional<UserModel> getByEmail(UserEmail email) {
    try (Connection connection = dataSource.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(SQL_SELECT_BY_EMAIL)) {

      statement.setString(1, email.value());

      try (ResultSet resultSet = statement.executeQuery()) {
        if (!resultSet.next()) {
          return Optional.empty();
        }

        return Optional.of(
                UserPersistenceMapper.fromResultSetToModel(resultSet)
        );
      }

    } catch (SQLException exception) {
      throw PersistenceException.becauseUserFindByEmailFailed(
              email.value(), exception
      );
    }
  }
}