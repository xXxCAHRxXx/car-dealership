package ru.cahr.domain.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import ru.cahr.domain.car.EnginePower;

@Converter(autoApply = true)
public class EnginePowerConverter implements AttributeConverter<EnginePower, Integer> {
    @Override
    public Integer convertToDatabaseColumn(EnginePower attribute) {
        return attribute.getValue();
    }

    @Override
    public EnginePower convertToEntityAttribute(Integer dbData) {
        return new EnginePower(dbData);
    }
}
