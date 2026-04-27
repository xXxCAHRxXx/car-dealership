package ru.cahr.presentation.mapping;

import org.mapstruct.Mapper;
import ru.cahr.application.contracts.models.DetailDto;
import ru.cahr.domain.car.Detail;

@Mapper(componentModel = "spring")
public interface DetailMapper {
    DetailDto toDto(Detail detail);
}
