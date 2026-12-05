package com.rabb.vehicles.application.port.out;

import com.rabb.vehicles.domain.model.EmailDestinationModel;

public interface EmailSenderPort {
    void send(EmailDestinationModel destination);
}