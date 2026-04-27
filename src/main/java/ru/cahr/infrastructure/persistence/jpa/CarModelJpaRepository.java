package ru.cahr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.cahr.domain.car.CarModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CarModelJpaRepository extends JpaRepository<CarModel, UUID> {
    Optional<CarModel> findByIdAndRemovedFalse(UUID id);

    List<CarModel> findAllByRemovedFalse();
}
