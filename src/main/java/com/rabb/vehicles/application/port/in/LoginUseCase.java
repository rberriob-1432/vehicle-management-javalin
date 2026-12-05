package com.rabb.vehicles.application.port.in;

import com.rabb.vehicles.application.service.dto.command.LoginCommand;
import com.rabb.vehicles.domain.model.UserModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface LoginUseCase {
  UserModel execute(@NotNull @Valid LoginCommand command);
}
