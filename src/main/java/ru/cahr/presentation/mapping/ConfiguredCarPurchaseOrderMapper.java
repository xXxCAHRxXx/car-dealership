package ru.cahr.presentation.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.cahr.application.contracts.models.ConfiguredCarPurchaseOrderDto;
import ru.cahr.domain.orders.configured.ConfiguredCarPurchaseOrder;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class, CarMapper.class})
public interface ConfiguredCarPurchaseOrderMapper {
    @Mapping(source = "state.state", target = "state")
    ConfiguredCarPurchaseOrderDto toDto(ConfiguredCarPurchaseOrder order);

    List<ConfiguredCarPurchaseOrderDto> toDtoList(List<ConfiguredCarPurchaseOrder> orders);
}
