package ru.cahr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import ru.cahr.domain.car.Car;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CarJpaRepository extends JpaRepository<Car, UUID>,
                                          JpaSpecificationExecutor<Car> {
    @EntityGraph(attributePaths = {"model", "details"})
    Optional<Car> findByIdAndRemovedFalse(UUID id);

    @EntityGraph(attributePaths = {"model", "details"})
    List<Car> findAllByRemovedFalse();
}
