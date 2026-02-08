package com.iAcademy.mapper;

import com.iAcademy.Document.Subject;
import com.iAcademy.dtos.SubjectDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")

public interface SubjectMapper {


    SubjectDto toDto(Subject sudject);
   Subject toEntity(SubjectDto dto);

    void updateFromDto(SubjectDto dto, @MappingTarget Subject sudject);

}
