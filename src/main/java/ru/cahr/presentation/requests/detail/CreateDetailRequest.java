package ru.cahr.presentation.requests.detail;

import java.math.BigDecimal;

public record CreateDetailRequest(
        String model,
        String name,
        BigDecimal price
) {
}
