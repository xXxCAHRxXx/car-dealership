package ru.cahr.application.contracts.servicies;

import ru.cahr.domain.car.Detail;
import ru.cahr.presentation.requests.detail.CreateDetailRequest;
import ru.cahr.presentation.requests.detail.UpdateDetailRequest;

import java.util.UUID;

public interface DetailService {
    Detail create(CreateDetailRequest request);

    void remove(UUID detailId);

    Detail update(UUID detailId, UpdateDetailRequest request);
}
