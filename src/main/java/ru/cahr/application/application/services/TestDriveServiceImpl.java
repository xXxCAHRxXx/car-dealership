package ru.cahr.application.application.services;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.cahr.application.abstractions.persistence.repositories.CarRepository;
import ru.cahr.application.abstractions.persistence.repositories.TestDriveRepository;
import ru.cahr.application.abstractions.persistence.repositories.UserRepository;
import ru.cahr.presentation.requests.test_drive.SignUpTestDriveRequest;
import ru.cahr.presentation.requests.test_drive.UpdateTestDriveRequest;
import ru.cahr.application.contracts.servicies.TestDriveService;
import ru.cahr.domain.car.Car;
import ru.cahr.domain.orders.testdrive.TestDrive;
import ru.cahr.domain.users.User;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TestDriveServiceImpl implements TestDriveService {
    @NonNull
    private final TestDriveRepository testDriveRepository;

    @NonNull
    private final CarRepository carRepository;

    @NonNull
    private final UserRepository userRepository;

    @Transactional
    @Override
    public TestDrive signUp(SignUpTestDriveRequest request) {
        User client = userRepository.getById(request.clientId());
        Car car = carRepository.getById(request.carId());

        if (!car.isAvailableOnTestDrive())
            throw new IllegalArgumentException("Error: car with id " + request.carId() + " is not available on test drive.");

        if (request.date().isBefore(ZonedDateTime.now()))
            throw new IllegalArgumentException("Error: date of test drive in the past: " + request.date());

        var testDrive = new TestDrive(
                client,
                car,
                request.date()
        );

        return testDriveRepository.save(testDrive);
    }

    @Transactional
    @Override
    public void remove(UUID testDriveId) {
        testDriveRepository.remove(testDriveId);
    }

    @Transactional
    @Override
    public TestDrive update(UUID testDriveId, UpdateTestDriveRequest request) {
        TestDrive testDrive = testDriveRepository.getById(testDriveId);
        User newClient = request.newClientId() != null
                ? userRepository.getById(request.newClientId())
                : null;

        Car newCar = request.newCarId() != null
                ? carRepository.getById(request.newCarId())
                : null;

        testDrive.update(newClient, newCar, request.newDate());

        return testDriveRepository.save(testDrive);
    }

    @Transactional(readOnly = true)
    @Override
    public List<TestDrive> getRequests() {
        return testDriveRepository.getAll();
    }
}
