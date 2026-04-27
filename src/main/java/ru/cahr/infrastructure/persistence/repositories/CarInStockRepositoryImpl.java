package ru.cahr.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.cahr.application.abstractions.persistence.repositories.CarInStockRepository;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.domain.car.CarInStock;
import ru.cahr.domain.value_objects.Quantity;
import ru.cahr.infrastructure.persistence.jpa.CarInStockJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CarInStockRepositoryImpl implements CarInStockRepository {
    private final CarInStockJpaRepository carInStockJpaRepository;

    @Override
    public CarInStock getById(UUID id) {
        return carInStockJpaRepository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException("Error: car in stock not found with id " + id));
    }

    @Override
    public Optional<CarInStock> findById(UUID id) {
        return carInStockJpaRepository.findById(id);
    }

    @Override
    public List<CarInStock> getAll() {
        return carInStockJpaRepository.findAllByRemovedFalse();
    }

    @Override
    public CarInStock save(CarInStock carInStock) {
        return carInStockJpaRepository.save(carInStock);
    }
}
