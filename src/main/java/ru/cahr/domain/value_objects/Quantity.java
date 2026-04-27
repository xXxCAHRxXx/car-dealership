package ru.cahr.domain.value_objects;

import lombok.Getter;

@Getter
public class Quantity {
    private final long value;

    public Quantity(long value) {
        if (value < 0)
            throw new IllegalArgumentException("Error: quantity must bne positive.");

        this.value = value;
    }
}
