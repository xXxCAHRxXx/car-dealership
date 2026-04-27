package ru.cahr.presentation.controllers;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.cahr.presentation.mapping.CarModelMapper;
import ru.cahr.presentation.requests.car_model.CreateCarModelRequest;
import ru.cahr.presentation.requests.car_model.UpdateCarModelRequest;
import ru.cahr.application.contracts.models.CarModelDto;
import ru.cahr.application.contracts.servicies.CarModelService;

import java.util.UUID;

@RestController
@RequestMapping("/api/car-models")
@RequiredArgsConstructor
public class CarModelController {
    @NonNull
    private final CarModelService carModelService;

    @NonNull
    private final CarModelMapper carModelMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CarModelDto create(@RequestBody CreateCarModelRequest request) {
        return carModelMapper.toDto(carModelService.create(request));
    }

    @PatchMapping("/{carModelId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CarModelDto update(@PathVariable UUID carModelId,
                            @RequestBody UpdateCarModelRequest request) {
        return carModelMapper.toDto(carModelService.update(carModelId, request));
    }

    @DeleteMapping("/{carModelId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public void delete(@PathVariable UUID carModelId) {
        carModelService.remove(carModelId);
    }
}
