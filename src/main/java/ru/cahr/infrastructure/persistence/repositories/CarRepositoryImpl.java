package ru.cahr.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import ru.cahr.application.abstractions.persistence.repositories.CarRepository;
import ru.cahr.presentation.requests.car.FilterQueryCarRequest;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.domain.car.Car;
import ru.cahr.infrastructure.persistence.filters.CarSort;
import ru.cahr.infrastructure.persistence.filters.CarSpecifications;
import ru.cahr.infrastructure.persistence.jpa.CarJpaRepository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CarRepositoryImpl implements CarRepository {
    private final CarJpaRepository carJpaRepository;
    @Override
    public Car getById(UUID id) {
        return carJpaRepository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException("Error: car not found with id " + id));
    }

    @Override
    public Car save(Car car) {
        return carJpaRepository.save(car);
    }

    @Override
    public void remove(UUID id) {
        Car car = getById(id);
        car.setRemoved(true);
        carJpaRepository.save(car);
    }

    @Override
    public List<Car> query(FilterQueryCarRequest query) {
        return carJpaRepository.findAll(
                CarSpecifications.build(query),
                CarSort.build(query)
        );
    }
}
