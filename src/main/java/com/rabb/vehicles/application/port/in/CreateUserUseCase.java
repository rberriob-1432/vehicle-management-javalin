package com.rabb.vehicles.application.port.in;
import com.rabb.vehicles.application.service.dto.command.CreateUserCommand;
import com.rabb.vehicles.domain.model.UserModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface CreateUserUseCase {
    UserModel execute(@NotNull @Valid CreateUserCommand command);
}