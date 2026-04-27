package ru.cahr.application.application.services;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.cahr.application.abstractions.persistence.repositories.CarModelRepository;
import ru.cahr.application.abstractions.persistence.repositories.DetailRepository;
import ru.cahr.presentation.requests.car_model.CreateCarModelRequest;
import ru.cahr.presentation.requests.car_model.UpdateCarModelRequest;
import ru.cahr.application.contracts.servicies.CarModelService;
import ru.cahr.domain.car.CarModel;

import java.util.ArrayList;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CarModelServiceImpl implements CarModelService {
    @NonNull
    private final DetailRepository detailRepository;

    @NonNull
    private final CarModelRepository carModelRepository;

    @Transactional
    @Override
    public CarModel create(CreateCarModelRequest request) {
        detailRepository.getByIds(new ArrayList<>(request.compatibleDetailIds()));

        CarModel carModel = new CarModel(
                request.brand(),
                request.model(),
                request.compatibleDetailIds());

        return carModelRepository.save(carModel);
    }

    @Transactional
    @Override
    public void remove(UUID carModelId) {
        carModelRepository.remove(carModelId);
    }

    @Transactional
    @Override
    public CarModel update(UUID carModelId, UpdateCarModelRequest request) {
        detailRepository.getByIds(new ArrayList<>(request.newCompatibleDetailIds()));

        CarModel carModel = carModelRepository.getById(carModelId);
        carModel.update(request.newBrand(), request.newModel(), request.newCompatibleDetailIds());

        return carModelRepository.save(carModel);
    }
}
