package ru.cahr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.cahr.domain.users.User;

import java.util.Optional;
import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<User, UUID> {
    Optional<User> findByKeycloakIdAndRemovedFalse(String keycloakId);

    Optional<User> findByIdAndRemovedFalse(UUID id);
}
