package ru.cahr.presentation.requests.car_model;

import java.util.Set;
import java.util.UUID;

public record CreateCarModelRequest(
        String brand,
        String model,
        Set<UUID> compatibleDetailIds
) {
}
