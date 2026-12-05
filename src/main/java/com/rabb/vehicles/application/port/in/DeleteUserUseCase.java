package com.rabb.vehicles.application.port.in;
import com.rabb.vehicles.application.service.dto.command.DeleteUserCommand;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface DeleteUserUseCase {
    void execute(@NotNull @Valid DeleteUserCommand command);
}