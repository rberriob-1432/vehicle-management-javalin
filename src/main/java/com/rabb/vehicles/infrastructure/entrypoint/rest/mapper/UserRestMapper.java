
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

    public static UserRestResponse toResponse(UserModel user) {
        return new UserRestResponse(
                user.getId().value(),
                user.getName().value(),
                user.getEmail().value(),
                user.getRole().name(),
                user.getStatus().name()
        );
    }

    public static List<UserRestResponse> toResponseList(
            List<UserModel> users) {
        return users.stream()
                .map(UserRestMapper::toResponse)
                .toList();
    }

    public static CreateUserCommand toCreateCommand(
            CreateUserRestRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public static GetUserByIdQuery toGetByIdQuery(String id) {

        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public static UpdateUserCommand toUpdateCommand(
            String id,
            UpdateUserRestRequest request) {

        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public static DeleteUserCommand toDeleteCommand(String id) {

        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
