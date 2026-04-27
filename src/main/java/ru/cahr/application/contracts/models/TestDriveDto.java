package ru.cahr.application.contracts.models;

import java.time.ZonedDateTime;
import java.util.UUID;

public record TestDriveDto(UUID id, UserDto client, CarDto car, ZonedDateTime date) {
}
