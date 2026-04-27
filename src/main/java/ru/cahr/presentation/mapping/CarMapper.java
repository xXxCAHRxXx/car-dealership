package ru.cahr.presentation.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.cahr.application.contracts.models.CarDto;
import ru.cahr.domain.car.Car;
import ru.cahr.domain.car.Detail;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface CarMapper {
    @Mapping(source = "model.brand", target = "brand")
    @Mapping(source = "model.model", target = "model")
    @Mapping(source = "enginePower.value", target = "enginePower")
    @Mapping(source = "engineVolume.value", target = "engineVolume")
    @Mapping(source = "details", target = "detailIds")
    @Mapping(source = "availableOnTestDrive", target = "isAvailableOnTestDrive")
    CarDto toDto(Car car);

    default List<UUID> mapDetailIds(List<Detail> details) {
        return details.stream()
                .map(Detail::getId)
                .toList();
    }

    List<CarDto> toDtoList(List<Car> cars);
}
