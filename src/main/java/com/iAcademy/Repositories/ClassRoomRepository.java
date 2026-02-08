package com.iAcademy.Repositories;

import com.iAcademy.Document.ClassRoom;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClassRoomRepository  extends MongoRepository<ClassRoom,String> {


    List<ClassRoom> findBySubjectId(String subjectId);



}

