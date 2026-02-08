package com.iAcademy.Document;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document
public class Grades {
    @Id

    private   String id;
    private String studentId;
    private String subjectId;
    private double Grade;
}
