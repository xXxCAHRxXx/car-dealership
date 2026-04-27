package ru.cahr.application.contracts.models;

import java.util.Set;
import java.util.UUID;

public record CarModelDto(UUID id, String brand, String model, Set<UUID> compatibleDetailIds) {
}
