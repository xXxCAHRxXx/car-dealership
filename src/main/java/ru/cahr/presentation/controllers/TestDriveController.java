package ru.cahr.presentation.controllers;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.cahr.presentation.mapping.TestDriveMapper;
import ru.cahr.presentation.requests.test_drive.SignUpTestDriveRequest;
import ru.cahr.presentation.requests.test_drive.UpdateTestDriveRequest;
import ru.cahr.application.contracts.models.TestDriveDto;
import ru.cahr.application.contracts.servicies.TestDriveService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/test-drives")
@RequiredArgsConstructor
public class TestDriveController {
    @NonNull
    private final TestDriveService testDriveService;

    @NonNull
    private final TestDriveMapper testDriveMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public List<TestDriveDto> get() {
        return testDriveMapper.toDtoList(testDriveService.getRequests());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public TestDriveDto signUp(@RequestBody SignUpTestDriveRequest request) {
        return testDriveMapper.toDto(testDriveService.signUp(request));
    }

    @PutMapping("/{testDriveId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public TestDriveDto update(@PathVariable UUID testDriveId,
                               @RequestBody UpdateTestDriveRequest request) {
        return testDriveMapper.toDto(testDriveService.update(testDriveId, request));
    }

    @DeleteMapping("/{testDriveId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public void delete(@PathVariable UUID testDriveId) {
        testDriveService.remove(testDriveId);
    }
}
