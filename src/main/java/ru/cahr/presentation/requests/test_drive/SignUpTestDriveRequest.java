package ru.cahr.presentation.requests.test_drive;

import java.time.ZonedDateTime;
import java.util.UUID;

public record SignUpTestDriveRequest(
        UUID clientId,
        UUID carId,
        ZonedDateTime date
) {
}
