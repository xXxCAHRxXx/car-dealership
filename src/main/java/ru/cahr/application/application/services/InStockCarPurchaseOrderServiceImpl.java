package ru.cahr.application.application.services;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.cahr.application.abstractions.persistence.repositories.CarInStockRepository;
import ru.cahr.application.abstractions.persistence.repositories.CarRepository;
import ru.cahr.application.abstractions.persistence.repositories.InStockCarPurchaseOrderRepository;
import ru.cahr.application.abstractions.persistence.repositories.UserRepository;
import ru.cahr.application.contracts.security.CurrentUserProvider;
import ru.cahr.domain.users.Role;
import ru.cahr.presentation.requests.instock_order.AddCarsInStockRequest;
import ru.cahr.presentation.requests.instock_order.RegisterInStockCarPurchaseOrderRequest;
import ru.cahr.presentation.requests.instock_order.RemoveCarsInStockRequest;
import ru.cahr.application.contracts.servicies.InStockCarPurchaseOrderService;
import ru.cahr.domain.car.Car;
import ru.cahr.domain.car.CarInStock;
import ru.cahr.domain.orders.instock.InStockCarPurchaseOrder;
import ru.cahr.domain.orders.instock.states.RegisteredState;
import ru.cahr.domain.users.User;
import ru.cahr.domain.value_objects.Quantity;

import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

@Service
@RequiredArgsConstructor
public class InStockCarPurchaseOrderServiceImpl implements InStockCarPurchaseOrderService {
    @NonNull
    private final InStockCarPurchaseOrderRepository inStockCarPurchaseOrderRepository;

    @NonNull
    private final CarRepository carRepository;

    @NonNull
    private final CarInStockRepository carInStockRepository;

    @NonNull
    private final UserRepository userRepository;

    @NonNull
    private final CurrentUserProvider currentUserProvider;

    @Transactional
    @Override
    public CarInStock addCarsInStock(UUID carId, AddCarsInStockRequest request) {
        Car car = carRepository.getById(carId);
        Quantity quantity = new Quantity(request.quantity());

        CarInStock carInStock = carInStockRepository.findById(carId)
                .map(existing -> {
                    existing.add(quantity);
                    return existing;
                })
                .orElseGet(() -> new CarInStock(car, quantity));

        return carInStockRepository.save(carInStock);
    }

    @Transactional
    @Override
    public void removeCarsInStock(UUID carId, RemoveCarsInStockRequest request) {
        CarInStock carInStock = carInStockRepository.getById(carId);
        carInStock.remove(new Quantity(request.quantity()));

        carInStockRepository.save(carInStock);
    }

    @Transactional(readOnly = true)
    @Override
    public List<CarInStock> viewCarsInStock() {
        return carInStockRepository.getAll();
    }

    @Transactional(readOnly = true)
    @Override
    public InStockCarPurchaseOrder getById(UUID orderId) {
        return inStockCarPurchaseOrderRepository.getById(orderId);
    }

    @Transactional(readOnly = true)
    @Override
    public List<InStockCarPurchaseOrder> viewInStockCarPurchaseOrders() {
        if (currentUserProvider.hasRole(Role.USER)) {
            return inStockCarPurchaseOrderRepository
                    .getAllByClientId(currentUserProvider.getCurrentUser().getId());
        }

        return inStockCarPurchaseOrderRepository.getAll();
    }

    @Transactional
    @Override
    public InStockCarPurchaseOrder register(RegisterInStockCarPurchaseOrderRequest request) {
        User client = currentUserProvider.getCurrentUser();
        User manager = userRepository.getById(request.managerId());
        CarInStock carInStock = carInStockRepository.getById(request.carId());

        InStockCarPurchaseOrder order = new InStockCarPurchaseOrder(
                client,
                manager,
                carInStock.getCar(),
                new RegisteredState()
        );

        order = inStockCarPurchaseOrderRepository.save(order);
        removeCarsInStock(request.carId(), new RemoveCarsInStockRequest(1));

        return order;
    }

    @Transactional
    @Override
    public InStockCarPurchaseOrder markAsApprovedByManager(UUID orderId) {
        return updateOrderState(orderId, InStockCarPurchaseOrder::markAsApprovedByManager);
    }

    @Transactional
    @Override
    public InStockCarPurchaseOrder markAsPendingPayment(UUID orderId) {
        return updateOrderState(orderId, InStockCarPurchaseOrder::markAsPendingPayment);
    }

    @Transactional
    @Override
    public InStockCarPurchaseOrder markAsPaid(UUID orderId) {
        return updateOrderState(orderId, InStockCarPurchaseOrder::markAsPaid);
    }

    @Transactional
    @Override
    public InStockCarPurchaseOrder markAsReadyForPickUp(UUID orderId) {
        return updateOrderState(orderId, InStockCarPurchaseOrder::markAsReadyForPickUp);
    }

    @Transactional
    @Override
    public InStockCarPurchaseOrder markAsCompleted(UUID orderId) {
        return updateOrderState(orderId, InStockCarPurchaseOrder::markAsCompleted);
    }

    @Transactional
    @Override
    public InStockCarPurchaseOrder markAsCancelled(UUID orderId) {
        return updateOrderState(orderId, InStockCarPurchaseOrder::markAsCancelled);
    }

    private InStockCarPurchaseOrder updateOrderState(UUID orderId, Consumer<InStockCarPurchaseOrder> stateTransition) {
        InStockCarPurchaseOrder order = inStockCarPurchaseOrderRepository.getById(orderId);
        stateTransition.accept(order);

        return inStockCarPurchaseOrderRepository.save(order);
    }
}
