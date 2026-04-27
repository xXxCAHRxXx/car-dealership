package ru.cahr.presentation.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.cahr.application.contracts.models.InStockCarPurchaseOrderDto;
import ru.cahr.domain.orders.instock.InStockCarPurchaseOrder;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class, CarMapper.class})
public interface InStockCarPurchaseOrderMapper {

    @Mapping(source = "state.state", target = "state")
    InStockCarPurchaseOrderDto toDto(InStockCarPurchaseOrder order);

    List<InStockCarPurchaseOrderDto> toDtoList(List<InStockCarPurchaseOrder> orders);
}
