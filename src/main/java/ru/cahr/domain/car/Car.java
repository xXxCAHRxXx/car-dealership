package ru.cahr.domain.car;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import ru.cahr.domain.car.exceptions.IncompatibleComponentException;
import ru.cahr.domain.base_entity.BaseEntity;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "cars")
@Getter
@Access(AccessType.FIELD)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Car extends BaseEntity {
    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id", nullable = false)
    private CarModel model;

    @NonNull
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal basePrice;

    @NonNull
    @Column(nullable = false)
    private String body;

    @NonNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EngineFuel engineFuel;

    @NonNull
    @Column(name = "engine_power", nullable = false)
    private EnginePower enginePower;

    @NonNull
    @Column(name = "engine_volume", nullable = false)
    private EngineVolume engineVolume;

    @NonNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Transmission transmission;

    @NonNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Steering steering;

    @NonNull
    @Column(nullable = false)
    private String color;

    @Column(nullable = false)
    private boolean isAvailableOnTestDrive;

    @NonNull
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "car_details",
            joinColumns = @JoinColumn(name = "car_id"),
            inverseJoinColumns = @JoinColumn(name = "detail_id")
    )
    private List<Detail> details;

    public Car(@NonNull CarModel model, @NonNull BigDecimal basePrice, @NonNull String body,
               @NonNull EngineFuel engineFuel, @NonNull EnginePower enginePower, @NonNull EngineVolume engineVolume,
               @NonNull Transmission transmission, @NonNull Steering steering, @NonNull String color, boolean isAvailableOnTestDrive,
               @NonNull List<Detail> details) {
        for (Detail detail : details) {
            if (!model.isCompatible(detail))
                throw new IncompatibleComponentException("Error: detail " + detail.getName() + "is not compatible with model " + model.getModel());
        }

        this.model = model;
        this.basePrice = basePrice;
        this.body = body;
        this.engineFuel = engineFuel;
        this.enginePower = enginePower;
        this.engineVolume = engineVolume;
        this.transmission = transmission;
        this.steering = steering;
        this.color = color;
        this.isAvailableOnTestDrive = isAvailableOnTestDrive;
        this.details = details;
    }

    public void update(BigDecimal basePrice, String body, EngineFuel engineFuel,
                       EnginePower enginePower, EngineVolume engineVolume,
                       Transmission transmission, Steering steering,
                       String color, Boolean isAvailableOnTestDrive, List<Detail> details) {
        if (details != null) {
            for (Detail detail : details) {
                if (!model.isCompatible(detail))
                    throw new IncompatibleComponentException("Error: detail " + detail.getName() + "is not compatible with model " + model.getModel());
            }

            this.details = details;
        }

        if (basePrice != null)
            this.basePrice = basePrice;

        if (body != null)
            this.body = body;

        if (engineFuel != null)
            this.engineFuel = engineFuel;

        if (enginePower != null)
            this.enginePower = enginePower;

        if (engineVolume != null)
            this.engineVolume = engineVolume;

        if (transmission != null)
            this.transmission = transmission;

        if (steering != null)
            this.steering = steering;

        if (color != null)
            this.color = color;

        if (isAvailableOnTestDrive !=null)
            this.isAvailableOnTestDrive = isAvailableOnTestDrive;
    }

    public BigDecimal calcCost() {
        BigDecimal total = basePrice;

        for (Detail detail : details)
            total = total.add(detail.getPrice());

        return total;
    }
}
