package ru.cahr.domain.car;

import jakarta.persistence.*;
import lombok.*;
import ru.cahr.domain.base_entity.BaseEntity;

import java.math.BigDecimal;

@Entity
@Table(name = "details")
@Getter
@Access(AccessType.FIELD)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
public class Detail extends BaseEntity {
    @NonNull
    @Column(nullable = false)
    private String model;

    @NonNull
    @Column(nullable = false)
    private String name;

    @NonNull
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal price;

    public void update(String model, String name, BigDecimal price) {
        if (model != null)
            this.model = model;

        if (name != null)
            this.name = name;

        if (price != null)
            this.price = price;
    }
}
