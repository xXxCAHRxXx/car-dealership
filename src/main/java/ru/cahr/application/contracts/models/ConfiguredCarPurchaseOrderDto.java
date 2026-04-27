package ru.cahr.application.contracts.models;

import ru.cahr.domain.orders.configured.states.ConfiguredCarPurchaseOrderState;

import java.util.UUID;

public record ConfiguredCarPurchaseOrderDto(
        UUID id,
        UserDto client,
        UserDto manager,
        CarDto car,
        ConfiguredCarPurchaseOrderState state
) {
}
