package ru.cahr.application.abstractions.persistence.repositories;

import ru.cahr.domain.orders.testdrive.TestDrive;

import java.util.List;
import java.util.UUID;

public interface TestDriveRepository {
    TestDrive getById(UUID id);

    List<TestDrive> getAll();

    TestDrive save(TestDrive testDrive);

    void remove(UUID id);
}
