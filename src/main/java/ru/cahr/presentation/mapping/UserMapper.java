package ru.cahr.presentation.mapping;

import org.mapstruct.Mapper;
import ru.cahr.application.contracts.models.UserDto;
import ru.cahr.domain.users.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
}
