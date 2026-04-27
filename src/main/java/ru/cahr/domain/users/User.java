package ru.cahr.domain.users;

import jakarta.persistence.*;
import lombok.*;
import ru.cahr.domain.base_entity.BaseEntity;

@Entity
@Table(name = "users")
@Getter
@Access(AccessType.FIELD)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
public class User extends BaseEntity {
    @NonNull
    @Column(name = "keycloak_id", unique = true)
    private String keycloakId;
}
