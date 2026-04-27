package ru.cahr.presentation.controllers;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.cahr.presentation.mapping.CarMapper;
import ru.cahr.presentation.requests.car.CreateCarRequest;
import ru.cahr.presentation.requests.car.FilterQueryCarRequest;
import ru.cahr.presentation.requests.car.UpdateCarRequest;
import ru.cahr.application.contracts.models.CarDto;
import ru.cahr.application.contracts.servicies.CarService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {
    @NonNull
    private final CarService carService;

    @NonNull
    private final CarMapper carMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarDto> get(@RequestBody FilterQueryCarRequest request) {
        return carMapper.toDtoList(carService.query(request));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CarDto create(@RequestBody CreateCarRequest request) {
        return carMapper.toDto(carService.create(request));
    }

    @PatchMapping("/{carId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public CarDto updateCar(@PathVariable UUID carId,
                            @RequestBody UpdateCarRequest request) {
        return carMapper.toDto(carService.update(carId, request));
    }

    @DeleteMapping("/{carId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public void updateCar(@PathVariable UUID carId) {
        carService.remove(carId);
    }
}
