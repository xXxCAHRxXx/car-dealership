package ru.cahr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.cahr.domain.orders.testdrive.TestDrive;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TestDriveJpaRepository extends JpaRepository<TestDrive, UUID> {
    @EntityGraph(attributePaths = {"client", "car", "car.model"})
    Optional<TestDrive> findByIdAndRemovedFalse(UUID id);

    @EntityGraph(attributePaths = {"client", "car", "car.model"})
    List<TestDrive> findAllByRemovedFalse();
}
