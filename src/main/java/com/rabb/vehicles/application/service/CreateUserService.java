package com.rabb.vehicles.application.service;
import com.rabb.vehicles.application.port.in.CreateUserUseCase;
import com.rabb.vehicles.application.port.out.GetUserByEmailPort;
import com.rabb.vehicles.application.port.out.SaveUserPort;
import com.rabb.vehicles.application.service.dto.command.CreateUserCommand;
import com.rabb.vehicles.application.service.mapper.UserApplicationMapper;
import com.rabb.vehicles.domain.exception.UserAlreadyExistsException;
import com.rabb.vehicles.domain.model.UserModel;
import com.rabb.vehicles.domain.valueobject.UserEmail;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Set;
import jakarta.validation.ConstraintViolation;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateUserService implements CreateUserUseCase {

    private final SaveUserPort saveUserPort;
    private final GetUserByEmailPort getUserByEmailPort;
    private final EmailNotificationService emailNotificationService;
    private final Validator validator;

    @Override
    public UserModel execute(final CreateUserCommand command) {
        validateCommand(command);

        final UserEmail email = new UserEmail(command.email());
        ensureEmailIsNotTaken(email);

        final UserModel userToSave = UserApplicationMapper.fromCreateCommandToModel(command);
        final UserModel savedUser = saveUserPort.save(userToSave);

        emailNotificationService.notifyUserCreated(savedUser, command.password());

        return savedUser;
    }

    private void validateCommand(final CreateUserCommand command) {
        final Set<ConstraintViolation<CreateUserCommand>> violations = validator.validate(command);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }

    private void ensureEmailIsNotTaken(final UserEmail email) {
        getUserByEmailPort
                .getByEmail(email)
                .ifPresent(
                        ignored -> {
                            throw UserAlreadyExistsException.becauseEmailAlreadyExists(email.value());
                        });
    }
}