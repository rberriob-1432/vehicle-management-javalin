package com.rabb.vehicles.application.port.out;

import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserEmail;
import java.util.Optional;

public interface GetUserByEmailPort {
  Optional<UserModel> getByEmail(UserEmail email);
}
