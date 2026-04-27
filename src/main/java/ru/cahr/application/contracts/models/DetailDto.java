package ru.cahr.application.contracts.models;

import java.math.BigDecimal;
import java.util.UUID;

public record DetailDto(UUID id, String model, String name, BigDecimal price) {
}
