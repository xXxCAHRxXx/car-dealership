package ru.cahr.application.abstractions.persistence.repositories;

import ru.cahr.domain.car.Detail;

import java.util.List;
import java.util.UUID;

public interface DetailRepository {
    Detail getById(UUID id);

    List<Detail> getByIds(List<UUID> ids);

    Detail save(Detail detail);

    void remove(UUID id);
}
