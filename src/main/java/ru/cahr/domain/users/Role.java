package ru.cahr.domain.users;

import lombok.RequiredArgsConstructor;

import java.util.EnumSet;
import java.util.Set;

@RequiredArgsConstructor
public enum Role {
    USER,
    MANAGER,

    WAREHOUSE_ADMIN,
    ADMIN,
}
