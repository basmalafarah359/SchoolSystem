package com.iAcademy.mapper;

import com.iAcademy.Document.ClassRoom;
import com.iAcademy.dtos.ClassRoomDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")

public interface ClassRoomMapper {

    ClassRoomDto toDto (ClassRoom classRoom);
    ClassRoom toEntity(ClassRoomDto dto);
    void updateFromDto(ClassRoomDto dto, @MappingTarget ClassRoom classRoom);
}
