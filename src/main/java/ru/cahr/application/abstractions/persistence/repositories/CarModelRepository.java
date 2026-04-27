package ru.cahr.application.abstractions.persistence.repositories;

import ru.cahr.domain.car.CarModel;

import java.util.UUID;

public interface CarModelRepository {
    CarModel getById(UUID id);

    CarModel save(CarModel carModel);

    void remove(UUID id);
}
