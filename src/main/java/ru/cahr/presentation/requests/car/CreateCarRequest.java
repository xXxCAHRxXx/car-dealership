package ru.cahr.presentation.requests.car;

import ru.cahr.domain.car.EngineFuel;
import ru.cahr.domain.car.Steering;
import ru.cahr.domain.car.Transmission;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CreateCarRequest(
        UUID carModelId,
        BigDecimal basePrice,
        String body,
        EngineFuel engineFuel,
        Integer enginePower,
        Double engineVolume,
        Transmission transmission,
        Steering steering,
        String color,
        Boolean isAvailableOnTestDrive,
        List<UUID> detailIds
) {
}
