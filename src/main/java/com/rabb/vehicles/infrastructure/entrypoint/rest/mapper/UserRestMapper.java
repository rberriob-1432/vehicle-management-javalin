package com.rabb.vehicles.infrastructure.entrypoint.rest.mapper;

import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.application.service.dto.command.CreateUserCommand;
import com.rabb.vehicles.application.service.dto.command.DeleteUserCommand;
import com.rabb.vehicles.application.service.dto.command.UpdateUserCommand;
import com.rabb.vehicles.application.service.dto.query.GetUserByIdQuery;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.CreateUserRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.request.UpdateUserRestRequest;
import com.rabb.vehicles.infrastructure.entrypoint.rest.dto.response.UserRestResponse;

import java.util.List;

public final class UserRestMapper {

    private UserRestMapper() {
    }

    public static UserRestResponse toResponse(final UserModel user) {
        return new UserRestResponse(
                user.getId().value(),
                user.getName().value(),
                user.getEmail().value(),
                user.getRole().name(),
                user.getStatus().name()
        );
    }

    public static List<UserRestResponse> toResponseList(
            final List<UserModel> users
    ) {
        return users.stream()
                .map(UserRestMapper::toResponse)
                .toList();
    }

    public static CreateUserCommand toCreateCommand(
            final CreateUserRestRequest request
    ) {
        return new CreateUserCommand(
                request.name(),
                request.email(),
                request.password(),
                request.role()
        );
    }

    public static GetUserByIdQuery toGetByIdQuery(final String id) {
        return new GetUserByIdQuery(id);
    }

    public static UpdateUserCommand toUpdateCommand(
            final String id,
            final UpdateUserRestRequest request
    ) {
        return new UpdateUserCommand(
                id,
                request.name(),
                request.email(),
                null,
                request.role(),
                request.status()
        );
    }

    public static DeleteUserCommand toDeleteCommand(final String id) {
        return new DeleteUserCommand(id);
    }
}
