package com.rabb.vehicles.application.service.mapper;

import com.rabb.vehicles.application.service.dto.command.CreateUserCommand;
import com.rabb.vehicles.application.service.dto.command.DeleteUserCommand;
import com.rabb.vehicles.application.service.dto.command.UpdateUserCommand;
import com.rabb.vehicles.application.service.dto.query.GetUserByIdQuery;
import com.rabb.vehicles.domain.enums.UserRole;
import com.rabb.vehicles.domain.enums.UserStatus;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserEmail;
import com.rabb.vehicles.domain.valueobject.UserId;
import com.rabb.vehicles.domain.valueobject.UserName;
import com.rabb.vehicles.domain.valueobject.UserPassword;
import lombok.experimental.UtilityClass;

import java.util.Objects;

@UtilityClass
public class UserApplicationMapper {

    public UserModel fromCreateCommandToModel(
            final CreateUserCommand command,
            final String id
    ) {
        return UserModel.create(
                new UserId(id),
                new UserName(command.name()),
                new UserEmail(command.email()),
                UserPassword.fromPlainText(command.password()),
                UserRole.fromString(command.role())
        );
    }

    public UserModel fromUpdateCommandToModel(
            final UpdateUserCommand command,
            final UserPassword currentPassword
    ) {
        final UserPassword passwordToUse =
                resolvePassword(command.password(), currentPassword);

        return new UserModel(
                new UserId(command.id()),
                new UserName(command.name()),
                new UserEmail(command.email()),
                passwordToUse,
                UserRole.fromString(command.role()),
                UserStatus.fromString(command.status())
        );
    }

    public UserId fromGetUserByIdQueryToUserId(
            final GetUserByIdQuery query
    ) {
        return new UserId(query.id());
    }

    public UserId fromDeleteCommandToUserId(
            final DeleteUserCommand command
    ) {
        return new UserId(command.id());
    }

    private UserPassword resolvePassword(
            final String newPlainPassword,
            final UserPassword currentPassword
    ) {
        if (Objects.isNull(newPlainPassword) || newPlainPassword.isBlank()) {
            return currentPassword;
        }

        return UserPassword.fromPlainText(newPlainPassword);
    }
}
