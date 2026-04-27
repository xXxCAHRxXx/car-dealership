package ru.cahr.presentation.controllers;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.cahr.presentation.mapping.ConfiguredCarPurchaseOrderMapper;
import ru.cahr.presentation.requests.configured_order.RegisterConfiguredCarPurchaseOrderRequest;
import ru.cahr.application.contracts.models.ConfiguredCarPurchaseOrderDto;
import ru.cahr.application.contracts.servicies.ConfiguredCarPurchaseOrderService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/configured-car-purchase-orders")
@RequiredArgsConstructor
public class ConfiguredCarPurchaseOrderController {
    @NonNull
    private final ConfiguredCarPurchaseOrderService configuredCarPurchaseOrderService;

    @NonNull
    private final ConfiguredCarPurchaseOrderMapper configuredCarPurchaseOrderMapper;

    @GetMapping("/{orderId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN') or (hasRole('USER') and @configuredCarOrderSecurity.isOwner(#orderId))")
    public ConfiguredCarPurchaseOrderDto getById(@PathVariable UUID orderId) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.getById(orderId));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<ConfiguredCarPurchaseOrderDto> getOrders() {
        return configuredCarPurchaseOrderMapper.toDtoList(
                configuredCarPurchaseOrderService.viewConfiguredCarPurchaseOrders());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('USER')")
    public ConfiguredCarPurchaseOrderDto register(@RequestBody RegisterConfiguredCarPurchaseOrderRequest request) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.register(request));
    }

    @PatchMapping("/{configuredCarPurchaseOrderId}/approve-by-warehouse")
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public ConfiguredCarPurchaseOrderDto approveByWarehouse(@PathVariable UUID configuredCarPurchaseOrderId) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.markAsApprovedByWareHouse(configuredCarPurchaseOrderId));
    }

    @PatchMapping("/{configuredCarPurchaseOrderId}/pending-payment")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public ConfiguredCarPurchaseOrderDto pendingPayment(@PathVariable UUID configuredCarPurchaseOrderId) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.markAsPendingPayment(configuredCarPurchaseOrderId));
    }

    @PatchMapping("/{configuredCarPurchaseOrderId}/pay")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public ConfiguredCarPurchaseOrderDto pay(@PathVariable UUID configuredCarPurchaseOrderId) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.markAsPaid(configuredCarPurchaseOrderId));
    }

    @PatchMapping("/{configuredCarPurchaseOrderId}/ready")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public ConfiguredCarPurchaseOrderDto ready(@PathVariable UUID configuredCarPurchaseOrderId) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.markAsReadyForPickUp(configuredCarPurchaseOrderId));
    }

    @PatchMapping("/{configuredCarPurchaseOrderId}/pending-delivery")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public ConfiguredCarPurchaseOrderDto pendingDelivery(@PathVariable UUID configuredCarPurchaseOrderId) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.markAsPendingDelivery(configuredCarPurchaseOrderId));
    }

    @PatchMapping("/{configuredCarPurchaseOrderId}/complete")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public ConfiguredCarPurchaseOrderDto complete(@PathVariable UUID configuredCarPurchaseOrderId) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.markAsCompleted(configuredCarPurchaseOrderId));
    }

    @PatchMapping("/{configuredCarPurchaseOrderId}/cancel")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN') or (hasRole('USER') and @configuredCarOrderSecurity.isOwner(#configuredCarPurchaseOrderId))")
    public ConfiguredCarPurchaseOrderDto cancel(@PathVariable UUID configuredCarPurchaseOrderId) {
        return configuredCarPurchaseOrderMapper.toDto(
                configuredCarPurchaseOrderService.markAsCancelled(configuredCarPurchaseOrderId));
    }
}
