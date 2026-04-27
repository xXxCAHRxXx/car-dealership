package ru.cahr.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.cahr.application.abstractions.persistence.repositories.UserRepository;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.domain.users.User;
import ru.cahr.infrastructure.persistence.jpa.UserJpaRepository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {
    private final UserJpaRepository userJpaRepository;

    @Override
    public User getById(UUID id) {
        return userJpaRepository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException("Error: user not found with id " + id));
    }

    @Override
    public Optional<User> findByKeycloakId(String keycloackId) {
        return userJpaRepository.findByKeycloakIdAndRemovedFalse(keycloackId);
    }

    @Override
    public User save(User user) {
        return userJpaRepository.save(user);
    }

    @Override
    public void remove(UUID id) {
        User user = getById(id);
        user.setRemoved(true);
        userJpaRepository.save(user);
    }
}
