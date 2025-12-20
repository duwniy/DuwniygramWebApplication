package org.example.tg.mapper;

import org.example.tg.dto.UserRegistrationDto;
import org.example.tg.dto.UserResponseDto;
import org.example.tg.dto.UserShortDto;
import org.example.tg.dto.UserUpdateDto;
import org.example.tg.model.User;
import org.example.tg.repository.UserRepository;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDto toResponseDto(User user);
    UserShortDto toUserShortDto(User user);
    User toUser(UserRegistrationDto userRegistrationDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "isOnline", constant = "false")
    User toDto(UserRegistrationDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "email", ignore = true)
    void updateEntityFromDto(UserUpdateDto dto, @MappingTarget User user);
}
