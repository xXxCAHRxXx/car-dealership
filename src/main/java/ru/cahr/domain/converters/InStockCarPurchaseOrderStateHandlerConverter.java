package ru.cahr.domain.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import ru.cahr.domain.orders.instock.states.*;
import ru.cahr.domain.orders.instock.states.InStockCarPurchaseOrderState;
import ru.cahr.domain.orders.instock.states.InStockCarPurchaseOrderStateHandler;

@Converter(autoApply = true)
public class InStockCarPurchaseOrderStateHandlerConverter
        implements AttributeConverter<InStockCarPurchaseOrderStateHandler, String> {

    @Override
    public String convertToDatabaseColumn(InStockCarPurchaseOrderStateHandler attribute) {
        return attribute.getState().name();
    }

    @Override
    public InStockCarPurchaseOrderStateHandler convertToEntityAttribute(String dbData) {
        return switch (InStockCarPurchaseOrderState.valueOf(dbData)) {
            case REGISTERED -> new RegisteredState();
            case APPROVED_BY_MANAGER -> new ApprovedByManagerState();
            case PENDING_PAYMENT -> new PendingPaymentState();
            case PAID -> new PaidState();
            case READY_FOR_PICKUP -> new ReadyForPickUpState();
            case COMPLETED -> new CompletedState();
            case CANCELLED -> new CancelledState();
            default -> throw new IllegalArgumentException("Error: unknown state " + dbData);
        };
    }
}
