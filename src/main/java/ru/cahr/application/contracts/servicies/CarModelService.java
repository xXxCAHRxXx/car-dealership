package ru.cahr.application.contracts.servicies;

import ru.cahr.domain.car.CarModel;
import ru.cahr.presentation.requests.car_model.CreateCarModelRequest;
import ru.cahr.presentation.requests.car_model.UpdateCarModelRequest;

import java.util.UUID;

public interface CarModelService {
    CarModel create(CreateCarModelRequest request);

    void remove(UUID carModelId);

    CarModel update(UUID carModelId, UpdateCarModelRequest request);
}
