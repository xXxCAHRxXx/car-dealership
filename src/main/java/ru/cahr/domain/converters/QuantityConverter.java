package ru.cahr.domain.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import ru.cahr.domain.value_objects.Quantity;

@Converter(autoApply = true)
public class QuantityConverter implements AttributeConverter<Quantity, Long> {
    @Override
    public Long convertToDatabaseColumn(Quantity attribute) {
        return attribute.getValue();
    }

    @Override
    public Quantity convertToEntityAttribute(Long bdData) {
        return new Quantity(bdData);
    }
}
