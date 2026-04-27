package ru.cahr.application.contracts.servicies;

import ru.cahr.domain.orders.configured.ConfiguredCarPurchaseOrder;
import ru.cahr.presentation.requests.configured_order.RegisterConfiguredCarPurchaseOrderRequest;

import java.util.List;
import java.util.UUID;

public interface ConfiguredCarPurchaseOrderService {
    ConfiguredCarPurchaseOrder getById(UUID orderId);

    List<ConfiguredCarPurchaseOrder> viewConfiguredCarPurchaseOrders();

    ConfiguredCarPurchaseOrder register(RegisterConfiguredCarPurchaseOrderRequest request);

    ConfiguredCarPurchaseOrder markAsApprovedByWareHouse(UUID orderId);

    ConfiguredCarPurchaseOrder markAsPendingPayment(UUID orderId);

    ConfiguredCarPurchaseOrder markAsPaid(UUID orderId);

    ConfiguredCarPurchaseOrder markAsReadyForPickUp(UUID orderId);

    ConfiguredCarPurchaseOrder markAsPendingDelivery(UUID orderId);

    ConfiguredCarPurchaseOrder markAsCompleted(UUID orderId);

    ConfiguredCarPurchaseOrder markAsCancelled(UUID orderId);
}
