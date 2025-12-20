package org.example.tg.mapper;

import org.example.tg.dto.UserRegistrationDto;
import org.example.tg.dto.UserResponseDto;
import org.example.tg.dto.UserShortDto;
import org.example.tg.dto.UserUpdateDto;
import org.example.tg.model.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDto toResponseDto(User user);
    UserShortDto toShortDto(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "isOnline", constant = "false")
    @Mapping(target = "isActive", constant = "true")
    @Mapping(target = "lastSeen", ignore = true)
    @Mapping(target = "version", ignore = true)
    User toUser(UserRegistrationDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "userTag", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "isOnline", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateEntityFromDto(UserUpdateDto dto, @MappingTarget User user);
}