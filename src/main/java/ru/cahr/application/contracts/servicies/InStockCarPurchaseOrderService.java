package ru.cahr.application.contracts.servicies;

import ru.cahr.domain.car.CarInStock;
import ru.cahr.domain.orders.instock.InStockCarPurchaseOrder;
import ru.cahr.presentation.requests.instock_order.AddCarsInStockRequest;
import ru.cahr.presentation.requests.instock_order.RegisterInStockCarPurchaseOrderRequest;
import ru.cahr.presentation.requests.instock_order.RemoveCarsInStockRequest;

import java.util.List;
import java.util.UUID;

public interface InStockCarPurchaseOrderService {
    CarInStock addCarsInStock(UUID carId, AddCarsInStockRequest request);

    void removeCarsInStock(UUID carId, RemoveCarsInStockRequest requests);

    List<CarInStock> viewCarsInStock();

    InStockCarPurchaseOrder getById(UUID orderId);

    List<InStockCarPurchaseOrder> viewInStockCarPurchaseOrders();

    InStockCarPurchaseOrder register(RegisterInStockCarPurchaseOrderRequest request);

    InStockCarPurchaseOrder markAsApprovedByManager(UUID orderId);

    InStockCarPurchaseOrder markAsPendingPayment(UUID orderId);

    InStockCarPurchaseOrder markAsPaid(UUID orderId);

    InStockCarPurchaseOrder markAsReadyForPickUp(UUID orderId);

    InStockCarPurchaseOrder markAsCompleted(UUID orderId);

    InStockCarPurchaseOrder markAsCancelled(UUID orderId);
}
