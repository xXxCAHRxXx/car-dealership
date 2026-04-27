package ru.cahr.domain.orders.configured.states;

public class ReadyForPickUpState implements ConfiguredCarPurchaseOrderStateHandler {
    @Override
    public ConfiguredCarPurchaseOrderState getState() {
        return ConfiguredCarPurchaseOrderState.READY_FOR_PICKUP;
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
