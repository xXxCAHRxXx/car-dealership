package ru.cahr.domain.orders.instock.states;

public class CompletedState implements InStockCarPurchaseOrderStateHandler {
    @Override
    public InStockCarPurchaseOrderState getState() {
        return InStockCarPurchaseOrderState.COMPLETED;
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
        return false;
    }

    @Override
    public boolean canBeCanceled() {
        return false;
    }
}
