package com.rabb.vehicles.application.port.in;

import com.rabb.vehicles.application.service.dto.command.CreateVehiculoCommand;
import com.rabb.vehicles.domain.model.VehiculoModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface CreateVehiculoUseCase {

    VehiculoModel execute(@NotNull @Valid CreateVehiculoCommand command);
}