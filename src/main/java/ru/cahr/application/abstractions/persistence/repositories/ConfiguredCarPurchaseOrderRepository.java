package ru.cahr.application.abstractions.persistence.repositories;

import ru.cahr.domain.orders.configured.ConfiguredCarPurchaseOrder;

import java.util.List;
import java.util.UUID;

public interface ConfiguredCarPurchaseOrderRepository {
    ConfiguredCarPurchaseOrder getById(UUID id);

    List<ConfiguredCarPurchaseOrder> getAllByClientId(UUID clientId);

    List<ConfiguredCarPurchaseOrder> getAll();

    ConfiguredCarPurchaseOrder save(ConfiguredCarPurchaseOrder configuredCarPurchaseOrder);
}
