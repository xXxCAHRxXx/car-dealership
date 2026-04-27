package ru.cahr.infrastructure.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import ru.cahr.application.abstractions.persistence.repositories.ConfiguredCarPurchaseOrderRepository;

import java.util.UUID;

@Component("configuredCarOrderSecurity")
@RequiredArgsConstructor
public class ConfiguredCarOrderSecurity {
    private final ConfiguredCarPurchaseOrderRepository configuredOrderRepository;

    public boolean isOwner(UUID orderId) {
        String keycloakId = getKeycloakId();
        return configuredOrderRepository.getById(orderId)
                .getClient()
                .getKeycloakId()
                .equals(keycloakId);
    }

    private String getKeycloakId() {
        Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return jwt.getSubject();
    }
}
