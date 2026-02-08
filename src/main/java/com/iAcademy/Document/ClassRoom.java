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
public class ClassRoom {

        private String id;
        @Id
        private String name;
        private String StudentId;
        private String SubjectId;


    }

