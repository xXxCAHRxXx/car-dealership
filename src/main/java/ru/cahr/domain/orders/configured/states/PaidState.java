package ru.cahr.domain.orders.configured.states;

public class PaidState implements ConfiguredCarPurchaseOrderStateHandler {
    @Override
    public ConfiguredCarPurchaseOrderState getState() {
        return ConfiguredCarPurchaseOrderState.PAID;
    }

    @Override
    public boolean canBeRegistered() {
        return false;
    }

    @Override
    public boolean canBeApprovedByWareHouse() {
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
    public boolean canBePendingDelivery() {
        return true;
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
