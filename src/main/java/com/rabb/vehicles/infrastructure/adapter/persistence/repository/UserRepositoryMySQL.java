package com.rabb.vehicles.infrastructure.adapter.persistence.repository;

import com.rabb.vehicles.application.port.out.DeleteUserPort;
import com.rabb.vehicles.application.port.out.GetAllUsersPort;
import com.rabb.vehicles.application.port.out.GetUserByEmailPort;
import com.rabb.vehicles.application.port.out.GetUserByIdPort;
import com.rabb.vehicles.application.port.out.SaveUserPort;
import com.rabb.vehicles.application.port.out.UpdateUserPort;
import com.rabb.vehicles.domain.exception.UserNotFoundException;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserEmail;
import com.rabb.vehicles.domain.valueobject.UserId;
import com.rabb.vehicles.infrastructure.adapter.persistence.entity.UserEntity;
import com.rabb.vehicles.infrastructure.adapter.persistence.exception.PersistenceException;
import com.rabb.vehicles.infrastructure.adapter.persistence.mapper.UserPersistenceMapper;
import lombok.RequiredArgsConstructor;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class UserRepositoryMySQL implements
        SaveUserPort,
        GetUserByEmailPort,
        GetUserByIdPort,
        GetAllUsersPort,
        UpdateUserPort,
        DeleteUserPort {

  private static final String SQL_INSERT =
          "INSERT INTO users (id, name, email, password, role, status) " +
                  "VALUES (?, ?, ?, ?, ?, ?)";

  private static final String SQL_SELECT_BY_EMAIL =
          "SELECT id, name, email, password, role, status " +
                  "FROM users WHERE email = ? LIMIT 1";

  private static final String SQL_SELECT_BY_ID =
          "SELECT id, name, email, password, role, status " +
                  "FROM users WHERE id = ? LIMIT 1";

  private static final String SQL_SELECT_ALL =
          "SELECT id, name, email, password, role, status FROM users";

  private static final String SQL_UPDATE =
          "UPDATE users SET name = ?, email = ?, password = ?, " +
                  "role = ?, status = ? WHERE id = ?";

  private static final String SQL_DELETE =
          "DELETE FROM users WHERE id = ?";

  private final DataSource dataSource;

  @Override
  public UserModel save(UserModel user) {
    UserEntity entity = UserPersistenceMapper.fromModelToEntity(user);

    try (Connection connection = dataSource.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(SQL_INSERT)) {

      statement.setString(1, entity.id());
      statement.setString(2, entity.name());
      statement.setString(3, entity.email());
      statement.setString(4, entity.password());
      statement.setString(5, entity.role());
      statement.setString(6, entity.status());

      statement.executeUpdate();

      return user;

    } catch (SQLException exception) {
      throw PersistenceException.becauseUserSaveFailed(
              user.getId().value(), exception
      );
    }
  }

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

  @Override
  public Optional<UserModel> getById(UserId userId) {
    try (Connection connection = dataSource.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(SQL_SELECT_BY_ID)) {

      statement.setString(1, userId.value());

      try (ResultSet resultSet = statement.executeQuery()) {
        if (!resultSet.next()) {
          return Optional.empty();
        }

        return Optional.of(
                UserPersistenceMapper.fromResultSetToModel(resultSet)
        );
      }

    } catch (SQLException exception) {
      throw PersistenceException.becauseUserFindByIdFailed(
              userId.value(), exception
      );
    }
  }

  @Override
  public List<UserModel> getAll() {
    List<UserModel> users = new ArrayList<>();

    try (Connection connection = dataSource.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(SQL_SELECT_ALL);
         ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {
        users.add(
                UserPersistenceMapper.fromResultSetToModel(resultSet)
        );
      }

      return users;

    } catch (SQLException exception) {
      throw PersistenceException.becauseUserFindAllFailed(exception);
    }
  }

  @Override
  public UserModel update(UserModel user) {
    UserEntity entity = UserPersistenceMapper.fromModelToEntity(user);

    try (Connection connection = dataSource.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(SQL_UPDATE)) {

      statement.setString(1, entity.name());
      statement.setString(2, entity.email());
      statement.setString(3, entity.password());
      statement.setString(4, entity.role());
      statement.setString(5, entity.status());
      statement.setString(6, entity.id());

      int affectedRows = statement.executeUpdate();

      if (affectedRows == 0) {
        Optional<UserModel> existingUser = getById(user.getId());

        if (existingUser.isEmpty()) {
          throw UserNotFoundException.becauseIdWasNotFound(
                  user.getId().value()
          );
        }

        // MySQL puede devolver cero si los datos no cambiaron.
        return existingUser.get();
      }

      return getById(user.getId())
              .orElseThrow(() ->
                      UserNotFoundException.becauseIdWasNotFound(
                              user.getId().value()
                      )
              );

    } catch (SQLException exception) {
      throw PersistenceException.becauseUserUpdateFailed(
              user.getId().value(), exception
      );
    }
  }

  @Override
  public void delete(UserId userId) {
    try (Connection connection = dataSource.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(SQL_DELETE)) {

      statement.setString(1, userId.value());

      int affectedRows = statement.executeUpdate();

      if (affectedRows == 0) {
        throw UserNotFoundException.becauseIdWasNotFound(
                userId.value()
        );
      }

    } catch (SQLException exception) {
      throw PersistenceException.becauseUserDeleteFailed(
              userId.value(), exception
      );
    }
  }
}
