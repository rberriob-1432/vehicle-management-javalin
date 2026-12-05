package com.rabb.vehicles.application.port.in;
import com.rabb.vehicles.domain.model.UserModel;

import java.util.List;

public interface GetAllUsersUseCase {
    List<UserModel> execute();
}