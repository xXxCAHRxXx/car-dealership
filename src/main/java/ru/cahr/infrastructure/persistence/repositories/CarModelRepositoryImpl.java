package ru.cahr.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.cahr.application.abstractions.persistence.repositories.CarModelRepository;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.domain.car.CarModel;
import ru.cahr.infrastructure.persistence.jpa.CarModelJpaRepository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CarModelRepositoryImpl implements CarModelRepository {
    private final CarModelJpaRepository carModelJpaRepository;
    @Override
    public CarModel getById(UUID id) {
        return carModelJpaRepository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException("Error: car model not found with id " + id));
    }

    @Override
    public CarModel save(CarModel carModel) {
        return carModelJpaRepository.save(carModel);
    }

    @Override
    public void remove(UUID id) {
        CarModel carModel = getById(id);
        carModel.setRemoved(true);
        carModelJpaRepository.save(carModel);
    }
}
