package com.rabb.vehicles.application.port.out;
import com.rabb.vehicles.domain.model.VehiculoModel;
public interface UpdateVehiculoPort {

    VehiculoModel update(VehiculoModel vehiculo);
}