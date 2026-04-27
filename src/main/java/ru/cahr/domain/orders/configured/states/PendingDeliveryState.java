package ru.cahr.domain.orders.configured.states;

public class PendingDeliveryState implements ConfiguredCarPurchaseOrderStateHandler {

    @Override
    public ConfiguredCarPurchaseOrderState getState() {
        return ConfiguredCarPurchaseOrderState.PENDING_DELIVERY;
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
        return true;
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
