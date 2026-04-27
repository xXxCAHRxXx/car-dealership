package ru.cahr.presentation.requests.test_drive;

import java.time.ZonedDateTime;
import java.util.UUID;

public record UpdateTestDriveRequest(
        UUID newClientId,
        UUID newCarId,
        ZonedDateTime newDate
) {
}
