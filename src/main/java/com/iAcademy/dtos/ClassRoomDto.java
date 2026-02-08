package com.iAcademy.dtos;

import com.iAcademy.Document.ClassRoom;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassRoomDto {
    @NotBlank
    @Id
    private String id;
    @NotBlank
    private String name;
    @NotBlank
    private String studentId;
    @NotBlank
    private String subjectId;

    public ClassRoomDto(ClassRoom classRoom) {
        this.id = classRoom.getId();
        this.name = classRoom.getName();
        this.studentId = classRoom.getStudentId();
        this.subjectId = classRoom.getSubjectId();
    }
}




