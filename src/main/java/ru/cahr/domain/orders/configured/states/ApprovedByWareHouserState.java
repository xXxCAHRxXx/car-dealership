package ru.cahr.domain.orders.configured.states;

public class ApprovedByWareHouserState implements ConfiguredCarPurchaseOrderStateHandler {
    @Override
    public ConfiguredCarPurchaseOrderState getState() {
        return ConfiguredCarPurchaseOrderState.APPROVED_BY_WAREHOUSE;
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
        return true;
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
