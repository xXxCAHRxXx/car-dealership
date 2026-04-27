package ru.cahr.application.application.services;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.cahr.application.abstractions.persistence.repositories.CarRepository;
import ru.cahr.application.abstractions.persistence.repositories.ConfiguredCarPurchaseOrderRepository;
import ru.cahr.application.abstractions.persistence.repositories.DetailRepository;
import ru.cahr.application.abstractions.persistence.repositories.UserRepository;
import ru.cahr.application.contracts.security.CurrentUserProvider;
import ru.cahr.domain.users.Role;
import ru.cahr.presentation.requests.configured_order.RegisterConfiguredCarPurchaseOrderRequest;
import ru.cahr.application.application.services.exceptions.DomainValidationException;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.application.contracts.servicies.ConfiguredCarPurchaseOrderService;
import ru.cahr.domain.car.Car;
import ru.cahr.domain.car.Detail;
import ru.cahr.domain.orders.configured.ConfiguredCarPurchaseOrder;
import ru.cahr.domain.orders.configured.states.RegisteredState;
import ru.cahr.domain.users.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

@Service
@RequiredArgsConstructor
public class ConfiguredCarPurchaseOrderServiceImpl implements ConfiguredCarPurchaseOrderService {
    @NonNull
    private final ConfiguredCarPurchaseOrderRepository configuredCarPurchaseOrderRepository;

    @NonNull
    private final DetailRepository detailRepository;

    @NonNull
    private final CarRepository carRepository;

    @NonNull
    private final UserRepository userRepository;

    @NonNull
    private final CurrentUserProvider currentUserProvider;

    @Transactional(readOnly = true)
    @Override
    public ConfiguredCarPurchaseOrder getById(UUID orderId) {
        return configuredCarPurchaseOrderRepository.getById(orderId);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ConfiguredCarPurchaseOrder> viewConfiguredCarPurchaseOrders() {
        if (currentUserProvider.hasRole(Role.USER)) {
            return configuredCarPurchaseOrderRepository
                    .getAllByClientId(currentUserProvider.getCurrentUser().getId());
        }

        return configuredCarPurchaseOrderRepository.getAll();
    }

    @Transactional
    @Override
    public ConfiguredCarPurchaseOrder register(RegisterConfiguredCarPurchaseOrderRequest request) {
        User client = currentUserProvider.getCurrentUser();
        User manager = userRepository.getById(request.managerId());
        Car car = carRepository.getById(request.carId());

        if (request.detailIdsToAdd() == null || request.detailIdsToAdd().isEmpty())
            throw new DomainValidationException("Error: you need to add at least one detail while configure car.");

        ConfiguredCarPurchaseOrder order = new ConfiguredCarPurchaseOrder(
                client,
                manager,
                buildConfiguredCar(car, request.detailIdsToAdd(), request.detailsIdsToRemove()),
                new RegisteredState()
        );

        return configuredCarPurchaseOrderRepository.save(order);
    }

    @Transactional
    @Override
    public ConfiguredCarPurchaseOrder markAsApprovedByWareHouse(UUID orderId) {
        return updateOrderState(orderId, ConfiguredCarPurchaseOrder::markAsApprovedByWareHouse);
    }

    @Transactional
    @Override
    public ConfiguredCarPurchaseOrder markAsPendingPayment(UUID orderId) {
        return updateOrderState(orderId, ConfiguredCarPurchaseOrder::markAsPendingPayment);
    }

    @Transactional
    @Override
    public ConfiguredCarPurchaseOrder markAsPaid(UUID orderId) {
        return updateOrderState(orderId, ConfiguredCarPurchaseOrder::markAsPaid);
    }

    @Transactional
    @Override
    public ConfiguredCarPurchaseOrder markAsReadyForPickUp(UUID orderId) {
        return updateOrderState(orderId, ConfiguredCarPurchaseOrder::markAsReadyForPickUp);
    }

    @Transactional
    @Override
    public ConfiguredCarPurchaseOrder markAsPendingDelivery(UUID orderId) {
        return updateOrderState(orderId, ConfiguredCarPurchaseOrder::markAsPendingDelivery);
    }

    @Transactional
    @Override
    public ConfiguredCarPurchaseOrder markAsCompleted(UUID orderId) {
        return updateOrderState(orderId, ConfiguredCarPurchaseOrder::markAsCompleted);
    }

    @Transactional
    @Override
    public ConfiguredCarPurchaseOrder markAsCancelled(UUID orderId) {
        return updateOrderState(orderId, ConfiguredCarPurchaseOrder::markAsCancelled);
    }

    private ConfiguredCarPurchaseOrder updateOrderState(UUID orderId, Consumer<ConfiguredCarPurchaseOrder> stateTransition) {
        ConfiguredCarPurchaseOrder order = configuredCarPurchaseOrderRepository.getById(orderId);
        stateTransition.accept(order);

        return configuredCarPurchaseOrderRepository.save(order);
    }

    private Car buildConfiguredCar(Car car, List<UUID> detailsToAdd, List<UUID> detailsToRemove) {
        return carWithConfiguredDetails(car, buildDetailsList(car.getDetails(), detailsToAdd, detailsToRemove));
    }

    private List<Detail> buildDetailsList(List<Detail> existing, List<UUID> toAdd, List<UUID> toRemove) {
        List<Detail> details = new ArrayList<>(existing);

        removeDetails(details, toRemove);
        details.addAll(detailRepository.getByIds(toAdd));

        return details;
    }

    private void removeDetails(List<Detail> details, List<UUID> toRemove) {
        if (toRemove == null || toRemove.isEmpty()) return;

        List<UUID> toRemoveCopy = new ArrayList<>(toRemove);
        details.removeIf(detail -> toRemoveCopy.remove(detail.getId()));

        if (!toRemoveCopy.isEmpty())
            throw new EntityNotFoundException("Error: some details to remove are not present in the car: " + toRemoveCopy);
    }

    private Car carWithConfiguredDetails(Car car, List<Detail> details) {
        return new Car(
                car.getModel(),
                car.getBasePrice(),
                car.getBody(),
                car.getEngineFuel(),
                car.getEnginePower(),
                car.getEngineVolume(),
                car.getTransmission(),
                car.getSteering(),
                car.getColor(),
                car.isAvailableOnTestDrive(),
                details
        );
    }
}
