package com.rabb.vehicles.application.service.mapper;

import com.rabb.vehicles.application.port.in.UpdateUserUseCase;
import com.rabb.vehicles.application.port.out.GetUserByEmailPort;
import com.rabb.vehicles.application.port.out.GetUserByIdPort;
import com.rabb.vehicles.application.port.out.UpdateUserPort;
import com.rabb.vehicles.application.service.EmailNotificationService;
import com.rabb.vehicles.application.service.dto.command.UpdateUserCommand;
import com.rabb.vehicles.domain.exception.UserAlreadyExistsException;
import com.rabb.vehicles.domain.exception.UserNotFoundException;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserEmail;
import com.rabb.vehicles.domain.valueobject.UserId;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class UpdateUserService implements UpdateUserUseCase {

    private final UpdateUserPort updateUserPort;
    private final GetUserByIdPort getUserByIdPort;
    private final GetUserByEmailPort getUserByEmailPort;
    private final EmailNotificationService emailNotificationService;
    private final Validator validator;

    @Override
    public UserModel execute(final UpdateUserCommand command) {
        validateCommand(command);

        final UserId userId = new UserId(command.id());
        final UserModel current = findExistingUserOrFail(userId);
        final UserEmail newEmail = new UserEmail(command.email());

        ensureEmailIsNotTakenByAnotherUser(newEmail, userId);

        final UserModel userToUpdate =
                UserApplicationMapper.fromUpdateCommandToModel(command, current.getPassword());
        final UserModel updatedUser = updateUserPort.update(userToUpdate);

        emailNotificationService.notifyUserUpdated(updatedUser);

        return updatedUser;
    }

    private void validateCommand(final UpdateUserCommand command) {
        final Set<ConstraintViolation<UpdateUserCommand>> violations = validator.validate(command);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }

    private UserModel findExistingUserOrFail(final UserId userId) {
        return getUserByIdPort
                .getById(userId)
                .orElseThrow(() -> UserNotFoundException.becauseIdWasNotFound(userId.value()));
    }

    private void ensureEmailIsNotTakenByAnotherUser(final UserEmail newEmail, final UserId ownerId) {
        getUserByEmailPort
                .getByEmail(newEmail)
                .ifPresent(
                        found -> {
                            if (!found.getId().equals(ownerId)) {
                                throw UserAlreadyExistsException.becauseEmailAlreadyExists(newEmail.value());
                            }
                        });
    }
}