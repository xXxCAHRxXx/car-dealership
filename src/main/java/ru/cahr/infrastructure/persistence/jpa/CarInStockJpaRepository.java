package ru.cahr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.cahr.domain.car.CarInStock;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CarInStockJpaRepository extends JpaRepository<CarInStock, UUID> {
    @EntityGraph(attributePaths = {"car", "car.model", "car.details"})
    Optional<CarInStock> findByIdAndRemovedFalse(UUID id);

    @EntityGraph(attributePaths = {"car", "car.model", "car.details"})
    List<CarInStock> findAllByRemovedFalse();
}
