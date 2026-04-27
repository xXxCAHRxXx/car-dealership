package ru.cahr.domain.orders.instock.states;

public interface InStockCarPurchaseOrderStateHandler {
    InStockCarPurchaseOrderState getState();

    boolean canBeRegistered();

    boolean canBeApprovedByManager();

    boolean canBePendingPayment();

    boolean canBePaid();

    boolean canBeReadyForPickUp();

    boolean canBeCompleted();

    boolean canBeCanceled();
}
