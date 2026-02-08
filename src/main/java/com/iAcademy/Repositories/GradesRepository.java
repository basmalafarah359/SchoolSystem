package com.iAcademy.Repositories;

import com.iAcademy.Document.Grades;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradesRepository extends MongoRepository<Grades,String> {

    List<Grades> findByStudentId(String studentId);

}
