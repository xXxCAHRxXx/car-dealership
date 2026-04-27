package ru.cahr.domain.orders.configured.states;

public interface ConfiguredCarPurchaseOrderStateHandler {
    ConfiguredCarPurchaseOrderState getState();

    boolean canBeRegistered();

    boolean canBeApprovedByWareHouse();

    boolean canBePendingPayment();

    boolean canBePaid();

    boolean canBePendingDelivery();

    boolean canBeReadyForPickUp();

    boolean canBeCompleted();

    boolean canBeCanceled();
}
