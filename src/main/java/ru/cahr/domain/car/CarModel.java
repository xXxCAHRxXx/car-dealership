package ru.cahr.domain.car;

import jakarta.persistence.*;
import lombok.*;
import ru.cahr.domain.base_entity.BaseEntity;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "car_models")
@Getter
@Access(AccessType.FIELD)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
public class CarModel extends BaseEntity {
    @NonNull
    @Column(nullable = false)
    private String brand;

    @NonNull
    @Column(nullable = false)
    private String model;

    @NonNull
    @ElementCollection
    @CollectionTable(
            name = "car_model_compatible_details",
            joinColumns = @JoinColumn(name = "model_id")
    )
    @Column(name = "detail_id", nullable = false)
    private Set<UUID> compatibleDetailIds;

    public void update(String brand, String model, Set<UUID> compatibleDetailIds) {
        if (model != null)
            this.brand = brand;

        if (model != null)
            this.model = model;

        if (compatibleDetailIds != null)
            this.compatibleDetailIds = compatibleDetailIds;
    }

    public boolean isCompatible(Detail detail) {
        return compatibleDetailIds.contains(detail.getId());
    }
}
