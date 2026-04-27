package ru.cahr.application.contracts.security;

import ru.cahr.domain.users.Role;
import ru.cahr.domain.users.User;

public interface CurrentUserProvider {
    User getCurrentUser();
    boolean hasRole(Role role);
}
