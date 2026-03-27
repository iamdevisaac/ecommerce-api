package com.tajiriecommerce.store.mappers;

import com.tajiriecommerce.store.dtos.UserDto;
import com.tajiriecommerce.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel="spring")
public interface UserMapper {
//    @Mapping(target = "createdAt", expression="java(java.time.LocalDateTime.now())")

    public UserDto toDto(User user);
}
