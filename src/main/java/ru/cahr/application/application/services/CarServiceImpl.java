package ru.cahr.application.application.services;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.cahr.application.abstractions.persistence.repositories.CarModelRepository;
import ru.cahr.application.abstractions.persistence.repositories.CarRepository;
import ru.cahr.application.abstractions.persistence.repositories.DetailRepository;
import ru.cahr.presentation.requests.car.CreateCarRequest;
import ru.cahr.presentation.requests.car.FilterQueryCarRequest;
import ru.cahr.presentation.requests.car.UpdateCarRequest;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.application.contracts.servicies.CarService;
import ru.cahr.domain.car.*;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {
    @NonNull
    private final DetailRepository detailRepository;

    @NonNull
    private final CarModelRepository carModelRepository;

    @NonNull
    private final CarRepository carRepository;

    @Transactional
    @Override
    public Car create(CreateCarRequest request) {
        CarModel carModel = carModelRepository.getById(request.carModelId());

        List<Detail> details = detailRepository.getByIds(request.detailIds());
        if (details.size() != request.detailIds().size())
            throw new EntityNotFoundException("Error: some details do not exist.");

        Car car = new Car(
                carModel,
                request.basePrice(),
                request.body(),
                request.engineFuel(),
                new EnginePower(request.enginePower()),
                new EngineVolume(request.engineVolume()),
                request.transmission(),
                request.steering(),
                request.color(),
                request.isAvailableOnTestDrive(),
                details
        );

        return carRepository.save(car);
    }

    @Transactional
    @Override
    public void remove(UUID carId) {
        carRepository.remove(carId);
    }

    @Transactional
    @Override
    public Car update(UUID carId, UpdateCarRequest request) {
        Car car = carRepository.getById(carId);
        List<Detail> newDetails = request.newDetailIds() != null
                ? detailRepository.getByIds(request.newDetailIds())
                : null;

        car.update(
                request.newBasePrice(),
                request.newBody(),
                request.newEngineFuel(),
                new EnginePower(request.newEnginePower()),
                new EngineVolume(request.newEngineVolume()),
                request.newTransmission(),
                request.newSteering(),
                request.newColor(),
                request.newIsAvailableOnTestDrive(),
                newDetails);

        return carRepository.save(car);
    }

    @Transactional(readOnly = true)
    @Override
    public List<Car> query(FilterQueryCarRequest request) {
        return carRepository.query(request);
    }
}
