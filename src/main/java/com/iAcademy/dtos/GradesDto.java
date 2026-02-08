package com.iAcademy.dtos;

import com.iAcademy.Document.Grades;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GradesDto {
    @Id
    @NotBlank
    private String id;
    @NotBlank
    private String studentId;
    @NotBlank
    private String subjectId;
    @NotNull
    private double grade;

    public GradesDto(Grades grades) {
        this.id = grades.getId();
        this.studentId = grades.getStudentId();
        this.subjectId = grades.getSubjectId();
        this.grade = grades.getGrade();
    }
}






