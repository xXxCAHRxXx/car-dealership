package ru.cahr.presentation.requests.car;

import ru.cahr.domain.car.EngineFuel;
import ru.cahr.domain.car.Steering;
import ru.cahr.domain.car.Transmission;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record UpdateCarRequest(
        BigDecimal newBasePrice,
        String newBody,
        EngineFuel newEngineFuel,
        Integer newEnginePower,
        Double newEngineVolume,
        Transmission newTransmission,
        Steering newSteering,
        String newColor,
        Boolean newIsAvailableOnTestDrive,
        List<UUID> newDetailIds
) {
}
