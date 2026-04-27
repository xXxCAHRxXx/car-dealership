package ru.cahr.domain.orders.instock.states;

public class RegisteredState implements InStockCarPurchaseOrderStateHandler {

    @Override
    public InStockCarPurchaseOrderState getState() {
        return InStockCarPurchaseOrderState.REGISTERED;
    }

    @Override
    public boolean canBeRegistered() {
        return false;
    }

    @Override
    public boolean canBeApprovedByManager() {
        return true;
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
        return true;
    }
}
