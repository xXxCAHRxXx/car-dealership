package ru.cahr.presentation.controllers;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.cahr.presentation.mapping.CarInStockMapper;
import ru.cahr.presentation.mapping.InStockCarPurchaseOrderMapper;
import ru.cahr.presentation.requests.instock_order.AddCarsInStockRequest;
import ru.cahr.presentation.requests.instock_order.RegisterInStockCarPurchaseOrderRequest;
import ru.cahr.presentation.requests.instock_order.RemoveCarsInStockRequest;
import ru.cahr.application.contracts.models.CarInStockDto;
import ru.cahr.application.contracts.models.InStockCarPurchaseOrderDto;
import ru.cahr.application.contracts.servicies.InStockCarPurchaseOrderService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/in-stock-car-purchase-orders")
@RequiredArgsConstructor
public class InStockCarPurchaseOrderController {
    @NonNull
    private final InStockCarPurchaseOrderService inStockCarPurchaseOrderService;

    @NonNull
    private final CarInStockMapper carInStockMapper;

    @NonNull
    private final InStockCarPurchaseOrderMapper inStockCarPurchaseOrderMapper;

    @GetMapping("/cars-in-stock")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarInStockDto> getCarsInStock() {
        return carInStockMapper.toDtoList(
                inStockCarPurchaseOrderService.viewCarsInStock());
    }

    @PostMapping("/cars-in-stock/{carId}")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public CarInStockDto addCarInStock(@PathVariable UUID carId,
                                       @RequestBody AddCarsInStockRequest request) {
        return carInStockMapper.toDto(
                inStockCarPurchaseOrderService.addCarsInStock(carId, request));
    }

    @DeleteMapping("/cars-in-stock/{carId}")
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public void removeCarsInStock(@PathVariable UUID carId,
                                  @RequestBody RemoveCarsInStockRequest request) {
        inStockCarPurchaseOrderService.removeCarsInStock(carId, request);
    }

    @GetMapping("/{orderId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN') or (hasRole('USER') and @inStockCarOrderSecurity.isOwner(#orderId))")
    public InStockCarPurchaseOrderDto getById(@PathVariable UUID orderId) {
        return inStockCarPurchaseOrderMapper.toDto(
                inStockCarPurchaseOrderService.getById(orderId));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'WAREHOUSE_ADMIN', 'MANAGER', 'ADMIN')")
    public List<InStockCarPurchaseOrderDto> getOrders() {
        return inStockCarPurchaseOrderMapper.toDtoList(
                inStockCarPurchaseOrderService.viewInStockCarPurchaseOrders());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('USER', 'ADMIN')")
    public InStockCarPurchaseOrderDto register(@RequestBody RegisterInStockCarPurchaseOrderRequest request) {
        return inStockCarPurchaseOrderMapper.toDto(
                inStockCarPurchaseOrderService.register(request));
    }

    @PatchMapping("/{inStockCarPurchaseOrderId}/approve")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public InStockCarPurchaseOrderDto approve(@PathVariable UUID inStockCarPurchaseOrderId) {
        return inStockCarPurchaseOrderMapper.toDto(
                inStockCarPurchaseOrderService.markAsApprovedByManager(inStockCarPurchaseOrderId));
    }

    @PatchMapping("/{inStockCarPurchaseOrderId}/pending-payment")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public InStockCarPurchaseOrderDto pendingPayment(@PathVariable UUID inStockCarPurchaseOrderId) {
        return inStockCarPurchaseOrderMapper.toDto(
                inStockCarPurchaseOrderService.markAsPendingPayment(inStockCarPurchaseOrderId));
    }

    @PatchMapping("/{inStockCarPurchaseOrderId}/pay")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public InStockCarPurchaseOrderDto pay(@PathVariable UUID inStockCarPurchaseOrderId) {
        return inStockCarPurchaseOrderMapper.toDto(
                inStockCarPurchaseOrderService.markAsPaid(inStockCarPurchaseOrderId));
    }

    @PatchMapping("/{inStockCarPurchaseOrderId}/ready-for-pick-up")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public InStockCarPurchaseOrderDto readyForPickUp(@PathVariable UUID inStockCarPurchaseOrderId) {
        return inStockCarPurchaseOrderMapper.toDto(
                inStockCarPurchaseOrderService.markAsReadyForPickUp(inStockCarPurchaseOrderId));
    }

    @PatchMapping("/{inStockCarPurchaseOrderId}/complete")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public InStockCarPurchaseOrderDto complete(@PathVariable UUID inStockCarPurchaseOrderId) {
        return inStockCarPurchaseOrderMapper.toDto(
                inStockCarPurchaseOrderService.markAsCompleted(inStockCarPurchaseOrderId));
    }

    @PatchMapping("/{inStockCarPurchaseOrderId}/cancel")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN') or (hasRole('USER') and @inStockCarOrderSecurity.isOwner(#inStockCarPurchaseOrderId))")
    public InStockCarPurchaseOrderDto cancel(@PathVariable UUID inStockCarPurchaseOrderId) {
        return inStockCarPurchaseOrderMapper.toDto(
                inStockCarPurchaseOrderService.markAsCancelled(inStockCarPurchaseOrderId));
    }
}
