package ru.cahr.infrastructure.persistence.filters;

import org.springframework.data.domain.Sort;
import ru.cahr.presentation.requests.car.FilterQueryCarRequest;

public class CarSort {
    public static Sort build(FilterQueryCarRequest query) {
        if (query.sortField() == null) {
            return Sort.unsorted();
        }

        String field = switch (query.sortField()) {
            case PRICE -> "basePrice";
            case ENGINE_POWER -> "enginePower";
            case ENGINE_VOLUME -> "engineVolume";
            case BRAND -> "model.brand";
            default -> throw new IllegalArgumentException("Error: unknown sort field " + query.sortField());
        };

        return query.sortOrder() == FilterQueryCarRequest.SortOrder.DESC
                ? Sort.by(field).descending()
                : Sort.by(field).ascending();
    }
}
