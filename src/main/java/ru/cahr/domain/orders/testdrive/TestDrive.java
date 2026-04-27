package ru.cahr.domain.orders.testdrive;

import jakarta.persistence.*;
import lombok.*;

import ru.cahr.domain.car.Car;
import ru.cahr.domain.base_entity.BaseEntity;
import ru.cahr.domain.users.Role;
import ru.cahr.domain.users.User;

import java.time.ZonedDateTime;

@Entity
@Table(name = "test_drives")
@Getter
@Access(AccessType.FIELD)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
public class TestDrive extends BaseEntity {
    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private User client;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @NonNull
    @Column(nullable = false)
    private ZonedDateTime date;

    public void update(User client, Car car, ZonedDateTime date) {
        if (client != null)
            this.client = client;

        if (car != null)
            this.car = car;

        if (date != null)
            this.date = date;
    }
}
