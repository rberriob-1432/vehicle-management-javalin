package com.rabb.vehicles.application.service;
import com.rabb.vehicles.application.port.in.DeleteUserUseCase;
import com.rabb.vehicles.application.port.out.DeleteUserPort;
import com.rabb.vehicles.application.port.out.GetUserByIdPort;
import com.rabb.vehicles.application.service.dto.command.DeleteUserCommand;
import com.rabb.vehicles.application.service.mapper.UserApplicationMapper;
import com.rabb.vehicles.domain.exception.UserNotFoundException;
import com.rabb.vehicles.domain.valueobject.UserId;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class DeleteUserService implements DeleteUserUseCase {

    private final DeleteUserPort deleteUserPort;
    private final GetUserByIdPort getUserByIdPort;
    private final Validator validator;

    @Override
    public void execute(final DeleteUserCommand command) {
        validateCommand(command);

        final UserId userId = UserApplicationMapper.fromDeleteCommandToUserId(command);
        ensureUserExists(userId);
        deleteUserPort.delete(userId);
    }

    private void validateCommand(final DeleteUserCommand command) {
        final Set<ConstraintViolation<DeleteUserCommand>> violations = validator.validate(command);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }

    private void ensureUserExists(final UserId userId) {
        getUserByIdPort
                .getById(userId)
                .orElseThrow(() -> UserNotFoundException.becauseIdWasNotFound(userId.value()));
    }
}