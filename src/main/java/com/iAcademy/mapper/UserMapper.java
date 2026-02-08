package com.iAcademy.mapper;

import com.iAcademy.Document.User;
import com.iAcademy.dtos.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {


    UserDto toDto(User user);

    User toEntity(UserDto dto);

    void updateFromDto(UserDto dto, @MappingTarget User user);





}
