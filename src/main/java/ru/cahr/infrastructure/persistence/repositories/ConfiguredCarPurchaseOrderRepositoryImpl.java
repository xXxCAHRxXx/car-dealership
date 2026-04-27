package ru.cahr.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.cahr.application.abstractions.persistence.repositories.ConfiguredCarPurchaseOrderRepository;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.domain.orders.configured.ConfiguredCarPurchaseOrder;
import ru.cahr.infrastructure.persistence.jpa.ConfiguredCarPurchaseOrderJpaRepository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ConfiguredCarPurchaseOrderRepositoryImpl implements ConfiguredCarPurchaseOrderRepository {
    private final ConfiguredCarPurchaseOrderJpaRepository configuredCarPurchaseOrderJpaRepository;

    @Override
    public ConfiguredCarPurchaseOrder getById(UUID id) {
        return configuredCarPurchaseOrderJpaRepository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException("Error: configured car purchase order not found with id " + id));
    }

    @Override
    public List<ConfiguredCarPurchaseOrder> getAllByClientId(UUID clientId) {
        return configuredCarPurchaseOrderJpaRepository.findAllByClientIdAndRemovedFalse(clientId);
    }

    @Override
    public List<ConfiguredCarPurchaseOrder> getAll() {
        return configuredCarPurchaseOrderJpaRepository.findAllByRemovedFalse();
    }

    @Override
    public ConfiguredCarPurchaseOrder save(ConfiguredCarPurchaseOrder configuredCarPurchaseOrder) {
        return configuredCarPurchaseOrderJpaRepository.save(configuredCarPurchaseOrder);
    }
}
