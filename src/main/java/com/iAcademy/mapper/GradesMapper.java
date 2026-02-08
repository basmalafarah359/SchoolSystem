package com.iAcademy.mapper;

import com.iAcademy.Document.Grades;
import com.iAcademy.dtos.GradesDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")

public interface GradesMapper {

    GradesDto toDto (Grades grades);
    Grades toEntity(GradesDto grades);
    void updateFromDto(GradesDto dto, @MappingTarget Grades grades);

}
