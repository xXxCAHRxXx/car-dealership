package ru.cahr.presentation.mapping;

import org.mapstruct.Mapper;
import ru.cahr.application.contracts.models.CarModelDto;
import ru.cahr.domain.car.CarModel;

@Mapper(componentModel = "spring")
public interface CarModelMapper {
    CarModelDto toDto(CarModel carModel);
}
