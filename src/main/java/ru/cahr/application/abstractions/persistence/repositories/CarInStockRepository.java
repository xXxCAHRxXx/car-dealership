package ru.cahr.application.abstractions.persistence.repositories;

import ru.cahr.domain.car.CarInStock;
import ru.cahr.domain.value_objects.Quantity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CarInStockRepository {
    CarInStock getById(UUID id);

    Optional<CarInStock> findById(UUID id);

    List<CarInStock> getAll();

    CarInStock save(CarInStock carInStock);
}
