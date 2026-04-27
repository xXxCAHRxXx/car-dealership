package ru.cahr.domain.car;

import jakarta.persistence.*;
import lombok.*;
import ru.cahr.application.application.services.exceptions.DomainValidationException;
import ru.cahr.domain.base_entity.BaseEntity;
import ru.cahr.domain.value_objects.Quantity;

@Entity
@Table(name = "cars_in_stock")
@Getter
@Access(AccessType.FIELD)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
public class CarInStock extends BaseEntity {
    @NonNull
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @NonNull
    @Column(nullable = false)
    private Quantity quantity;

    public void add(@NonNull Quantity quantity) {
        this.quantity = new Quantity(this.quantity.getValue() + quantity.getValue());

        this.setRemoved(this.quantity.getValue() == 0);
    }

    public void remove(@NonNull Quantity quantity) {
        long currentQuantity = this.quantity.getValue();
        long toRemoveQuantity = quantity.getValue();

        if (currentQuantity < toRemoveQuantity)
            throw new DomainValidationException("Error: not enough cars in stock.");

        this.quantity = new Quantity(currentQuantity - toRemoveQuantity);

        this.setRemoved(this.quantity.getValue() == 0);
    }
}
