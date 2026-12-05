package com.rabb.vehicles.application.port.out;

import com.rabb.vehicles.domain.model.UserModel;

import java.util.List;

public interface GetAllUsersPort {
    List<UserModel> getAll();
}