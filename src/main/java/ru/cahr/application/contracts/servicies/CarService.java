package ru.cahr.application.contracts.servicies;

import ru.cahr.domain.car.Car;
import ru.cahr.presentation.requests.car.CreateCarRequest;
import ru.cahr.presentation.requests.car.FilterQueryCarRequest;
import ru.cahr.presentation.requests.car.UpdateCarRequest;

import java.util.List;
import java.util.UUID;

public interface CarService {
    Car create(CreateCarRequest request);

    Car update(UUID carId, UpdateCarRequest request);

    void remove(UUID carId);

    List<Car> query(FilterQueryCarRequest request);
}
