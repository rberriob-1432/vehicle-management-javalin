package com.rabb.vehicles.application.port.out;

import com.rabb.vehicles.domain.model.VehiculoModel;

import java.util.List;

public interface FindAllVehiculosPort {

    List<VehiculoModel> findAll();
}