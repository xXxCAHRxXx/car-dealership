package ru.cahr.domain.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import ru.cahr.domain.car.EngineVolume;

@Converter(autoApply = true)
public class EngineVolumeConverter implements AttributeConverter<EngineVolume, Double> {
    @Override
    public Double convertToDatabaseColumn(EngineVolume attribute) {
        return attribute.getValue();
    }

    @Override
    public EngineVolume convertToEntityAttribute(Double dbData) {
        return new EngineVolume(dbData);
    }
}
