package ru.cahr.domain.car;

import lombok.Getter;
import lombok.NonNull;

@Getter
public class EngineVolume implements Comparable<EngineVolume> {
    @NonNull
    private final Double value;

    public EngineVolume(@NonNull Double value) {
        if (value <= 0)
            throw new IllegalArgumentException("Error: engine power must be positive: " + value);

        this.value = value;
    }

    @Override
    public int compareTo(EngineVolume other) {
        return Double.compare(value, other.value);
    }
}
