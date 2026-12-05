package com.rabb.vehicles.infrastructure.adapter.persistence.exception;

public final class PersistenceException extends RuntimeException {

  private static final String VEHICLE_MESSAGE_SAVE =
          "Failed to save vehicle with plate: '%s'.";

  private static final String VEHICLE_MESSAGE_UPDATE =
          "Failed to update vehicle with plate: '%s'.";

  private static final String VEHICLE_MESSAGE_FIND =
          "Failed to find vehicle with plate: '%s'.";

  private static final String VEHICLE_MESSAGE_ALL =
          "Failed to retrieve all vehicles.";

  private static final String VEHICLE_MESSAGE_DELETE =
          "Failed to delete vehicle with plate: '%s'.";

  private static final String USER_MESSAGE_EMAIL =
          "Failed to find user with email: '%s'.";

  private static final String MESSAGE_CONNECTION =
          "Could not establish database connection.";

  private PersistenceException(String message, Throwable cause) {
    super(message, cause);
  }

  public static PersistenceException becauseVehicleSaveFailed(
          String placa, Throwable cause) {
    return new PersistenceException(
            String.format(VEHICLE_MESSAGE_SAVE, placa), cause);
  }

  public static PersistenceException becauseVehicleUpdateFailed(
          String placa, Throwable cause) {
    return new PersistenceException(
            String.format(VEHICLE_MESSAGE_UPDATE, placa), cause);
  }

  public static PersistenceException becauseVehicleFindByPlacaFailed(
          String placa, Throwable cause) {
    return new PersistenceException(
            String.format(VEHICLE_MESSAGE_FIND, placa), cause);
  }

  public static PersistenceException becauseVehicleFindAllFailed(
          Throwable cause) {
    return new PersistenceException(VEHICLE_MESSAGE_ALL, cause);
  }

  public static PersistenceException becauseVehicleDeleteFailed(
          String placa, Throwable cause) {
    return new PersistenceException(
            String.format(VEHICLE_MESSAGE_DELETE, placa), cause);
  }

  public static PersistenceException becauseUserFindByEmailFailed(
          String email, Throwable cause) {
    return new PersistenceException(
            String.format(USER_MESSAGE_EMAIL, email), cause);
  }

  public static PersistenceException becauseConnectionFailed(
          Throwable cause) {
    return new PersistenceException(MESSAGE_CONNECTION, cause);
  }
}