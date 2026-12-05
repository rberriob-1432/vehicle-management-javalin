package com.rabb.vehicles.application.port.in;

import com.rabb.vehicles.domain.model.VehiculoModel;

import java.util.List;

public interface GetAllVehiculosUseCase {

    List<VehiculoModel> execute();
}
