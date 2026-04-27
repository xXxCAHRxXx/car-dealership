package ru.cahr.application.contracts.models;


import ru.cahr.domain.car.EngineFuel;
import ru.cahr.domain.car.Steering;
import ru.cahr.domain.car.Transmission;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CarDto(UUID id, String model, String brand, BigDecimal basePrice, String body,
                     EngineFuel engineFuel, int enginePower, double engineVolume, Transmission transmission,
                     Steering steering, String color, boolean isAvailableOnTestDrive, List<UUID> detailIds) {

}
