package ru.cahr.domain.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import ru.cahr.domain.orders.configured.states.*;

@Converter(autoApply = true)
public class ConfiguredCarPurchaseOrderStateHandlerConverter
        implements AttributeConverter<ConfiguredCarPurchaseOrderStateHandler, String> {
    @Override
    public String convertToDatabaseColumn(ConfiguredCarPurchaseOrderStateHandler attribute) {
        return attribute.getState().name();
    }

    @Override
    public ConfiguredCarPurchaseOrderStateHandler convertToEntityAttribute(String dbData) {
        return switch (ConfiguredCarPurchaseOrderState.valueOf(dbData)) {
            case REGISTERED -> new RegisteredState();
            case APPROVED_BY_WAREHOUSE -> new ApprovedByWareHouserState();
            case PENDING_PAYMENT -> new PendingPaymentState();
            case PAID -> new PaidState();
            case READY_FOR_PICKUP -> new ReadyForPickUpState();
            case PENDING_DELIVERY -> new PendingDeliveryState();
            case COMPLETED -> new CompletedState();
            case CANCELLED -> new CancelledState();
            default -> throw new IllegalArgumentException("Error: unknown state " + dbData);
        };
    }
}
