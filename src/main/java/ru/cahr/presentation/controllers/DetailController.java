package ru.cahr.presentation.controllers;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.cahr.presentation.mapping.DetailMapper;
import ru.cahr.presentation.requests.detail.CreateDetailRequest;
import ru.cahr.presentation.requests.detail.UpdateDetailRequest;
import ru.cahr.application.contracts.models.DetailDto;
import ru.cahr.application.contracts.servicies.DetailService;

import java.util.UUID;

@RestController
@RequestMapping("/api/details")
@RequiredArgsConstructor
public class DetailController {
    @NonNull
    private final DetailService detailService;

    @NonNull
    private final DetailMapper detailMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public DetailDto create(@RequestBody CreateDetailRequest request) {
        return detailMapper.toDto(detailService.create(request));
    }

    @PatchMapping("/{detailId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public DetailDto update(@PathVariable UUID detailId,
                            @RequestBody UpdateDetailRequest request) {
        return detailMapper.toDto(detailService.update(detailId, request));
    }

    @DeleteMapping("/{detailId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public void delete(@PathVariable UUID detailId) {
        detailService.remove(detailId);
    }
}
