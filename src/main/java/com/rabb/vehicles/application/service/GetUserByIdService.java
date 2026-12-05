package com.rabb.vehicles.application.service;
import com.rabb.vehicles.application.port.in.GetUserByIdUseCase;
import com.rabb.vehicles.application.port.out.GetUserByIdPort;
import com.rabb.vehicles.application.service.dto.query.GetUserByIdQuery;
import com.rabb.vehicles.application.service.mapper.UserApplicationMapper;
import com.rabb.vehicles.domain.exception.UserNotFoundException;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserId;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class GetUserByIdService implements GetUserByIdUseCase {

    private final GetUserByIdPort getUserByIdPort;
    private final Validator validator;

    @Override
    public UserModel execute(final GetUserByIdQuery query) {
        validateQuery(query);

        final UserId userId = UserApplicationMapper.fromGetUserByIdQueryToUserId(query);
        return getUserByIdPort
                .getById(userId)
                .orElseThrow(() -> UserNotFoundException.becauseIdWasNotFound(userId.value()));
    }

    private void validateQuery(final GetUserByIdQuery query) {
        final Set<ConstraintViolation<GetUserByIdQuery>> violations = validator.validate(query);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }
}