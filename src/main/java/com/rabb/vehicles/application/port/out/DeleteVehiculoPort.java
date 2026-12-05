package com.rabb.vehicles.application.port.out;

import com.rabb.vehicles.domain.valueobject.VehiculoPlaca;

public interface DeleteVehiculoPort {

    void deleteByPlaca(VehiculoPlaca placa);
}