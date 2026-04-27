package ru.cahr.domain.orders.instock.states;

public enum InStockCarPurchaseOrderState {
    REGISTERED,
    APPROVED_BY_MANAGER,
    PENDING_PAYMENT,
    PAID,
    READY_FOR_PICKUP,
    COMPLETED,
    CANCELLED,
}
