package ru.cahr.application.contracts.models;

import ru.cahr.domain.users.Role;

import java.util.UUID;

public record UserDto(UUID id, Role role) {
}
