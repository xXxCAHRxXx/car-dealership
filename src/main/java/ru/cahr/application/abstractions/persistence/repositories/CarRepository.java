package ru.cahr.application.abstractions.persistence.repositories;

import ru.cahr.presentation.requests.car.FilterQueryCarRequest;
import ru.cahr.domain.car.Car;

import java.util.List;
import java.util.UUID;

public interface CarRepository {
    Car getById(UUID id);

    Car save(Car car);

    void remove(UUID id);

    List<Car> query(FilterQueryCarRequest query);
}
