package com.rabb.vehicles.application.port.in;
import com.rabb.vehicles.application.service.dto.query.GetVehiculoByPlacaQuery;
import com.rabb.vehicles.domain.model.VehiculoModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface GetVehiculoByPlacaUseCase {

    VehiculoModel execute(@NotNull @Valid GetVehiculoByPlacaQuery query);
}