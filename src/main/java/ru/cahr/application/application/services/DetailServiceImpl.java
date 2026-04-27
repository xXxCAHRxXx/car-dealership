package ru.cahr.application.application.services;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.cahr.application.abstractions.persistence.repositories.DetailRepository;
import ru.cahr.presentation.requests.detail.CreateDetailRequest;
import ru.cahr.presentation.requests.detail.UpdateDetailRequest;
import ru.cahr.application.contracts.servicies.DetailService;
import ru.cahr.domain.car.Detail;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DetailServiceImpl implements DetailService {
    @NonNull
    private final DetailRepository detailRepository;

    @Transactional
    @Override
    public Detail create(CreateDetailRequest request) {
        Detail detail = new Detail(
                request.model(),
                request.name(),
                request.price());

        return detailRepository.save(detail);
    }

    @Transactional
    @Override
    public void remove(UUID detailId) {
        detailRepository.remove(detailId);
    }

    @Transactional
    @Override
    public Detail update(UUID detailId, UpdateDetailRequest request) {
        Detail detail = detailRepository.getById(detailId);
        detail.update(request.newModel(), request.newName(), request.newPrice());

        return detailRepository.save(detail);
    }
}
