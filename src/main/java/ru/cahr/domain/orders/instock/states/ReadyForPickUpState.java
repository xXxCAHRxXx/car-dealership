package ru.cahr.domain.orders.instock.states;

public class ReadyForPickUpState implements InStockCarPurchaseOrderStateHandler {
    @Override
    public InStockCarPurchaseOrderState getState() {
        return InStockCarPurchaseOrderState.READY_FOR_PICKUP;
    }

    @Override
    public boolean canBeRegistered() {
        return false;
    }

    @Override
    public boolean canBeApprovedByManager() {
        return false;
    }

    @Override
    public boolean canBePendingPayment() {
        return false;
    }

    @Override
    public boolean canBePaid() {
        return false;
    }

    @Override
    public boolean canBeReadyForPickUp() {
        return false;
    }

    @Override
    public boolean canBeCompleted() {
        return true;
    }

    @Override
    public boolean canBeCanceled() {
        return false;
    }
}
