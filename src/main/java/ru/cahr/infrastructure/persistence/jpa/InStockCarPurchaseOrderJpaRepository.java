package ru.cahr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.cahr.domain.orders.instock.InStockCarPurchaseOrder;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface InStockCarPurchaseOrderJpaRepository extends JpaRepository<InStockCarPurchaseOrder, UUID> {
    @EntityGraph(attributePaths = {"client", "manager", "car", "car.model"})
    Optional<InStockCarPurchaseOrder> findByIdAndRemovedFalse(UUID id);

    @EntityGraph(attributePaths = {"client", "manager", "car", "car.model"})
    List<InStockCarPurchaseOrder> findAllByClientIdAndRemovedFalse(UUID clientId);

    @EntityGraph(attributePaths = {"client", "manager", "car", "car.model"})
    List<InStockCarPurchaseOrder> findAllByRemovedFalse();
}
