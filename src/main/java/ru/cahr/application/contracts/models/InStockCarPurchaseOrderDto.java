package ru.cahr.application.contracts.models;

import ru.cahr.domain.orders.instock.states.InStockCarPurchaseOrderState;

import java.util.UUID;

public record InStockCarPurchaseOrderDto(UUID id, UserDto client, UserDto manager,
                                         CarDto car, InStockCarPurchaseOrderState state) {
}
