package ru.cahr.presentation.requests.car;

import lombok.Builder;
import lombok.Singular;
import ru.cahr.domain.car.*;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record FilterQueryCarRequest(
        BigDecimal minPrice,
        BigDecimal maxPrice,
        @Singular("addBrand")
        List<String> brands,
        @Singular("addModel")
        List<String> models,
        @Singular("addBody")
        List<String> bodies,
        @Singular("addEngineFuel")
        List<EngineFuel> fuelTypes,
        Integer minEnginePower,
        Integer maxEnginePower,
        Double minEngineVolume,
        Double maxEngineVolume,
        @Singular("addTransmission")
        List<Transmission> transmissions,
        @Singular("addSteering")
        List<Steering> steerings,
        @Singular("addColor")
        List<String> colors,
        Boolean isAvailableOnTestDrive,

        SortField sortField,
        SortOrder sortOrder

) {
    public enum SortField {
        PRICE,
        ENGINE_POWER,
        ENGINE_VOLUME,
        BRAND,
    }

    public enum SortOrder {
        ASC,
        DESC
    }
}