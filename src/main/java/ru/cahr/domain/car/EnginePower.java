package ru.cahr.domain.car;

import lombok.Getter;
import lombok.NonNull;

@Getter
public class EnginePower implements Comparable<EnginePower> {
    @NonNull
    private final Integer value;

    public EnginePower(@NonNull Integer value) {
        if (value <= 0)
            throw new IllegalArgumentException("Error: engine power must be positive: " + value);

        this.value = value;
    }

    @Override
    public int compareTo(EnginePower other) {
        return Integer.compare(value, other.value);
    }
}
