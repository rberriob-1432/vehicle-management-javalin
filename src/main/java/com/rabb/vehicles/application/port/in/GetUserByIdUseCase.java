package com.rabb.vehicles.application.port.in;
import com.rabb.vehicles.application.service.dto.query.GetUserByIdQuery;
import com.rabb.vehicles.domain.model.UserModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface GetUserByIdUseCase {
    UserModel execute(@NotNull @Valid GetUserByIdQuery query);
}