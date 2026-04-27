package ru.cahr.presentation.requests.car_model;

import java.util.Set;
import java.util.UUID;

public record UpdateCarModelRequest(
        String newBrand,
        String newModel,
        Set<UUID> newCompatibleDetailIds
) {
}
