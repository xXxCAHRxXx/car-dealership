package ru.cahr.domain.orders.instock.states;

public class ApprovedByManagerState implements InStockCarPurchaseOrderStateHandler {
    @Override
    public InStockCarPurchaseOrderState getState() {
        return InStockCarPurchaseOrderState.APPROVED_BY_MANAGER;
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
        return true;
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
        return true;
    }
}
