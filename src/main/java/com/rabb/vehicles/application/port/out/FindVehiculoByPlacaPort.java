package com.rabb.vehicles.application.port.out;
import com.rabb.vehicles.domain.model.VehiculoModel;
import com.rabb.vehicles.domain.valueobject.VehiculoPlaca;
import java.util.Optional;

public interface FindVehiculoByPlacaPort {

    Optional<VehiculoModel> findByPlaca(VehiculoPlaca placa);
}