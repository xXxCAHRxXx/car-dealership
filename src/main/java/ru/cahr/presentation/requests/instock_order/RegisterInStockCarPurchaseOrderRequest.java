package ru.cahr.presentation.requests.instock_order;

import java.util.UUID;

public record RegisterInStockCarPurchaseOrderRequest(
        UUID managerId,
        UUID carId
) {
}
