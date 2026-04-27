package ru.cahr.domain.orders.configured.states;

public enum ConfiguredCarPurchaseOrderState {
    REGISTERED,
    APPROVED_BY_WAREHOUSE,
    PENDING_PAYMENT,
    PAID,
    PENDING_DELIVERY,
    READY_FOR_PICKUP,
    COMPLETED,
    CANCELLED,
}
