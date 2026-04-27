package ru.cahr.application.abstractions.persistence.repositories;

import ru.cahr.domain.orders.instock.InStockCarPurchaseOrder;

import java.util.List;
import java.util.UUID;

public interface InStockCarPurchaseOrderRepository {
    InStockCarPurchaseOrder getById(UUID id);

    List<InStockCarPurchaseOrder> getAllByClientId(UUID clientId);

    List<InStockCarPurchaseOrder> getAll();

    InStockCarPurchaseOrder save(InStockCarPurchaseOrder inStockCarPurchaseOrder);
}
