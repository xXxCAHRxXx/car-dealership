package ru.cahr.application.abstractions.persistence.repositories;

import ru.cahr.domain.users.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    User getById(UUID id);

    Optional<User> findByKeycloakId(String keycloackId);

    User save(User user);

    void remove(UUID id);
}
