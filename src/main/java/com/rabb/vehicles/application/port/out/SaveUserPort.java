package com.rabb.vehicles.application.port.out;


import com.rabb.vehicles.domain.model.UserModel;

public interface SaveUserPort {
    UserModel save(UserModel user);
}