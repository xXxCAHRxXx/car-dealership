package ru.cahr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.cahr.domain.orders.configured.ConfiguredCarPurchaseOrder;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ConfiguredCarPurchaseOrderJpaRepository extends JpaRepository<ConfiguredCarPurchaseOrder, UUID> {
    @EntityGraph(attributePaths = {"client", "manager", "car", "car.model"})
    Optional<ConfiguredCarPurchaseOrder> findByIdAndRemovedFalse(UUID id);

    @EntityGraph(attributePaths = {"client", "manager", "car", "car.model"})
    List<ConfiguredCarPurchaseOrder> findAllByClientIdAndRemovedFalse(UUID clientId);

    @EntityGraph(attributePaths = {"client", "manager", "car", "car.model"})
    List<ConfiguredCarPurchaseOrder> findAllByRemovedFalse();
}
