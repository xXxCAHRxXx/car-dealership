package ru.cahr.domain.orders.configured;

import jakarta.persistence.*;
import lombok.*;

import ru.cahr.domain.car.Car;
import ru.cahr.domain.base_entity.BaseEntity;
import ru.cahr.domain.orders.configured.states.*;
import ru.cahr.domain.users.Role;
import ru.cahr.domain.users.User;

@Entity
@Table(name = "configured_car_purchase_orders")
@Getter
@Access(AccessType.FIELD)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
public class ConfiguredCarPurchaseOrder extends BaseEntity {
    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private User client;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", nullable = false)
    private User manager;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @NonNull
    @Column(nullable = false)
    private ConfiguredCarPurchaseOrderStateHandler state;

    public void markAsApprovedByWareHouse() {
        if (!state.canBeApprovedByWareHouse())
            throw new IllegalStateException("Error: try to go in approved by warehouse state while in " + state.toString() + ".");

        state = new ApprovedByWareHouserState();
    }

    public void markAsPendingPayment() {
        if (!state.canBePendingPayment())
            throw new IllegalStateException("Error: try to go in pending payment state while in " + state.toString() + ".");

        state = new PendingPaymentState();
    }

    public void markAsPaid() {
        if (!state.canBePaid())
            throw new IllegalStateException("Error: try to go in paid state while in " + state.toString() + ".");

        state = new PaidState();
    }

    public void markAsReadyForPickUp() {
        if (!state.canBeReadyForPickUp())
            throw new IllegalStateException("Error: try to go in ready for pick up state while in " + state.toString() + ".");

        state = new ReadyForPickUpState();
    }

    public void markAsPendingDelivery() {
        if (!state.canBePendingDelivery())
            throw new IllegalStateException("Error: try to go in pending delivery state while in " + state.toString() + ".");

        state = new PendingDeliveryState();
    }

    public void markAsCompleted() {
        if (!state.canBeCompleted())
            throw new IllegalStateException("Error: try to go in completed state while in " + state.toString() + ".");

        state = new CompletedState();
    }

    public void markAsCancelled() {
        if (!state.canBeCanceled())
            throw new IllegalStateException("Error: try to go in cancelled state while in " + state.toString() + ".");

        state = new CancelledState();
    }
}
