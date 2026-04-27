package ru.cahr.domain.orders.configured.states;

public class RegisteredState implements ConfiguredCarPurchaseOrderStateHandler {

    @Override
    public ConfiguredCarPurchaseOrderState getState() {
        return ConfiguredCarPurchaseOrderState.REGISTERED;
    }

    @Override
    public boolean canBeRegistered() {
        return false;
    }

    @Override
    public boolean canBeApprovedByWareHouse() {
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
    public boolean canBePendingDelivery() {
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
