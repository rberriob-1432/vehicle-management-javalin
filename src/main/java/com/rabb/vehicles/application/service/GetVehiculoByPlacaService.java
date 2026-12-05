
package com.rabb.vehicles.application.service;

import com.rabb.vehicles.application.port.in.GetVehiculoByPlacaUseCase;
import com.rabb.vehicles.application.port.out.FindVehiculoByPlacaPort;
import com.rabb.vehicles.application.service.dto.query.GetVehiculoByPlacaQuery;
import com.rabb.vehicles.application.service.mapper.VehiculoApplicationMapper;
import com.rabb.vehicles.domain.exception.VehiculoNotFoundException;
import com.rabb.vehicles.domain.model.VehiculoModel;
import com.rabb.vehicles.domain.valueobject.VehiculoPlaca;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetVehiculoByPlacaService implements GetVehiculoByPlacaUseCase {

    private final FindVehiculoByPlacaPort findVehiculoByPlacaPort;
    private final Validator validator;

    @Override
    public VehiculoModel execute(final GetVehiculoByPlacaQuery query) {
        validateQuery(query);

        final VehiculoPlaca placa =
                VehiculoApplicationMapper
                        .fromGetVehiculoByPlacaQueryToVehiculoPlaca(query);

        final VehiculoModel vehiculo = findVehiculoByPlacaPort.findByPlaca(placa)
                .orElseThrow(() -> VehiculoNotFoundException
                        .becausePlateWasNotFound(placa.value()));

        log.info("Vehicle found successfully with plate: {}", placa.value());

        return vehiculo;
    }

    private void validateQuery(final GetVehiculoByPlacaQuery query) {
        final Set<ConstraintViolation<GetVehiculoByPlacaQuery>> violations =
                validator.validate(query);

        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }
}
