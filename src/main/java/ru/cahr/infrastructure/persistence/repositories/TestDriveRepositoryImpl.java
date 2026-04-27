package ru.cahr.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.cahr.application.abstractions.persistence.repositories.TestDriveRepository;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.domain.orders.testdrive.TestDrive;
import ru.cahr.infrastructure.persistence.jpa.TestDriveJpaRepository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class TestDriveRepositoryImpl implements TestDriveRepository {
    private final TestDriveJpaRepository testDriveJpaRepository;

    @Override
    public TestDrive getById(UUID id) {
        return testDriveJpaRepository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException("Error: test drive not found with id " + id));
    }

    @Override
    public List<TestDrive> getAll() {
        return testDriveJpaRepository.findAllByRemovedFalse();
    }

    @Override
    public TestDrive save(TestDrive testDrive) {
        return testDriveJpaRepository.save(testDrive);
    }

    @Override
    public void remove(UUID id) {
        TestDrive testDrive = getById(id);
        testDrive.setRemoved(true);
        testDriveJpaRepository.save(testDrive);
    }
}
