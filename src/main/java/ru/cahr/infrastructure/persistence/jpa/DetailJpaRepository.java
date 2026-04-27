package ru.cahr.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.cahr.domain.car.Detail;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DetailJpaRepository extends JpaRepository<Detail, UUID> {
    Optional<Detail> findByIdAndRemovedFalse(UUID id);

    List<Detail> findAllByRemovedFalse();

    List<Detail> findAllByIdInAndRemovedFalse(Collection<UUID> ids);
}
