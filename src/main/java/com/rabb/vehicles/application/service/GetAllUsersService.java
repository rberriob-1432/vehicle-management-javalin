package com.rabb.vehicles.application.service;
import com.rabb.vehicles.application.port.in.GetAllUsersUseCase;
import com.rabb.vehicles.application.port.out.GetAllUsersPort;
import com.rabb.vehicles.domain.model.UserModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllUsersService implements GetAllUsersUseCase {

    private final GetAllUsersPort getAllUsersPort;

    @Override
    public List<UserModel> execute() {
        return getAllUsersPort.getAll();
    }
}