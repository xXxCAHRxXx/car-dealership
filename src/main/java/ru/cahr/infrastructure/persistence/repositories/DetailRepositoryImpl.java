package ru.cahr.infrastructure.persistence.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.cahr.application.abstractions.persistence.repositories.DetailRepository;
import ru.cahr.application.application.services.exceptions.EntityNotFoundException;
import ru.cahr.domain.car.Detail;
import ru.cahr.infrastructure.persistence.jpa.DetailJpaRepository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class DetailRepositoryImpl implements DetailRepository {
    private final DetailJpaRepository detailJpaRepository;

    @Override
    public Detail getById(UUID id) {
        return detailJpaRepository.findByIdAndRemovedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException("Error: detail not found with id " + id));
    }

    @Override
    public List<Detail> getByIds(List<UUID> ids) {
        List<Detail> found = detailJpaRepository.findAllByIdInAndRemovedFalse(ids);

        if (found.size() != ids.size())
            throw new EntityNotFoundException("Error: some details not found");

        return found;
    }

    @Override
    public Detail save(Detail detail) {
        return detailJpaRepository.save(detail);
    }

    @Override
    public void remove(UUID id) {
        Detail detail = getById(id);
        detail.setRemoved(true);
        detailJpaRepository.save(detail);
    }
}
