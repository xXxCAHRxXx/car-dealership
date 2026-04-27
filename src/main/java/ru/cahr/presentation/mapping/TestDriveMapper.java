package ru.cahr.presentation.mapping;

import org.mapstruct.Mapper;
import ru.cahr.application.contracts.models.TestDriveDto;
import ru.cahr.domain.orders.testdrive.TestDrive;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class, CarMapper.class})
public interface TestDriveMapper {
    TestDriveDto toDto(TestDrive testDrive);

    List<TestDriveDto> toDtoList(List<TestDrive> testDrives);
}
