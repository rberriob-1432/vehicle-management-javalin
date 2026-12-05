package com.rabb.vehicles.application.port.out;

import com.rabb.vehicles.domain.valueobject.UserId;

public interface DeleteUserPort {
    void delete(UserId userId);
}