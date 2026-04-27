package ru.cahr.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.cahr.application.abstractions.persistence.repositories.InStockCarPurchaseOrderRepository;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.domain.orders.instock.InStockCarPurchaseOrder;
import ru.cahr.infrastructure.persistence.jpa.InStockCarPurchaseOrderJpaRepository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class InStockCarPurchaseOrderRepositoryImpl implements InStockCarPurchaseOrderRepository {
    private final InStockCarPurchaseOrderJpaRepository inStockCarPurchaseOrderJpaRepository;

    @Override
    public InStockCarPurchaseOrder getById(UUID id) {
        return inStockCarPurchaseOrderJpaRepository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException("Error: in stock car purchase order not found with id " + id));
    }

    @Override
    public List<InStockCarPurchaseOrder> getAllByClientId(UUID clientId) {
        return inStockCarPurchaseOrderJpaRepository.findAllByClientIdAndRemovedFalse(clientId);
    }

    @Override
    public List<InStockCarPurchaseOrder> getAll() {
        return inStockCarPurchaseOrderJpaRepository.findAllByRemovedFalse();
    }

    @Override
    public InStockCarPurchaseOrder save(InStockCarPurchaseOrder inStockCarPurchaseOrder) {
        return inStockCarPurchaseOrderJpaRepository.save(inStockCarPurchaseOrder);
    }
}
