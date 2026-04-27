package ru.cahr.presentation.requests.configured_order;

import java.util.List;
import java.util.UUID;

public record RegisterConfiguredCarPurchaseOrderRequest(
        UUID clientId,
        UUID managerId,
        UUID carId,
        List<UUID> detailIdsToAdd,
        List<UUID> detailsIdsToRemove
) {
}
