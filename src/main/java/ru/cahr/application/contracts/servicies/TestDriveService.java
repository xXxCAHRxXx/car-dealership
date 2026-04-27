package ru.cahr.application.contracts.servicies;

import ru.cahr.domain.orders.testdrive.TestDrive;
import ru.cahr.presentation.requests.test_drive.SignUpTestDriveRequest;
import ru.cahr.presentation.requests.test_drive.UpdateTestDriveRequest;

import java.util.List;
import java.util.UUID;

public interface TestDriveService {
    TestDrive signUp(SignUpTestDriveRequest request);

    void remove(UUID testDriveId);

    TestDrive update(UUID testDriveId, UpdateTestDriveRequest request);

    List<TestDrive> getRequests();
}
