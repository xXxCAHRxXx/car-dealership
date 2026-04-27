package ru.cahr.presentation.requests.detail;

import java.math.BigDecimal;

public record UpdateDetailRequest(
        String newModel,
        String newName,
        BigDecimal newPrice
) {
}
