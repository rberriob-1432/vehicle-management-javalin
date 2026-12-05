package com.rabb.vehicles.application.port.out;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserId;

import java.util.Optional;

public interface GetUserByIdPort {
    Optional<UserModel> getById(UserId userId);
}