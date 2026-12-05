package com.rabb.vehicles.application.port.in;
import com.rabb.vehicles.application.service.dto.command.UpdateVehiculoCommand;
import com.rabb.vehicles.domain.model.VehiculoModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface UpdateVehiculoUseCase {

    VehiculoModel execute(@NotNull @Valid UpdateVehiculoCommand command);
}