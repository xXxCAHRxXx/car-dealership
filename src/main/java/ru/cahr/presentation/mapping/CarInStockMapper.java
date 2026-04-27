package ru.cahr.presentation.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.cahr.application.contracts.models.CarInStockDto;
import ru.cahr.domain.car.CarInStock;

import java.util.List;

@Mapper(componentModel = "spring",
        uses = {CarMapper.class})
public interface CarInStockMapper {
    @Mapping(source = "quantity.value", target = "quantity")
    CarInStockDto toDto(CarInStock carInStock);

    List<CarInStockDto> toDtoList(List<CarInStock> carsInStock);
}
