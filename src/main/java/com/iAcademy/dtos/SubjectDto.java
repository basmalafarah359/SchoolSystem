package com.iAcademy.dtos;

import com.iAcademy.Document.Subject;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectDto {


    public SubjectDto(Subject entity) {
        this.id =entity.getId();
        this.name =entity.getName();
        this.totalGrade =entity.getTotalGrade();
        this.teacherId =entity.getTeacherId();


    }
@NotBlank
    private String name;
    @NotBlank
    private String id;
    @NotBlank
    private String teacherId;
    @NotNull
    private double totalGrade;
}





