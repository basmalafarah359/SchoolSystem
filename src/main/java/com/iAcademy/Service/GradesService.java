package com.iAcademy.Service;

import com.iAcademy.Document.Grades;
import com.iAcademy.Document.Subject;
import com.iAcademy.Repositories.GradesRepository;
import com.iAcademy.dtos.GradesDto;
import com.iAcademy.exceptions.ResourceNotFoundException;
import com.iAcademy.mapper.GradesMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class GradesService {
    private final GradesRepository repo;
    private final GradesMapper gradesMapper;


    public Grades creat(Grades grades) {
        return repo.save(grades);
    }

    public GradesDto create(GradesDto dto) {
        Grades grades = gradesMapper.toEntity(dto);
        Grades saved = repo.save(grades);
        return gradesMapper.toDto(saved);
    }


    public Grades read(String id) {

        return repo.findById(id).orElseThrow(()
                -> new ResourceNotFoundException("Grade with id " + id + " not found"));
    }


    public GradesDto getById(String id) {
        return gradesMapper.toDto(read(id));
    }


public Grades update(String id ,Grades newGrades){
   Grades old=read(id);

   old.setStudentId(newGrades.getStudentId());
   old.setGrade(newGrades.getGrade());
   old.setSubjectId(newGrades.getSubjectId());
   return repo.save(old);
}
    public GradesDto update(String id, GradesDto dto) {
        Grades old = read(id);
        gradesMapper.updateFromDto(dto, old);

        return gradesMapper.toDto(repo.save(old));
    }
public void delete(String id){
        read(id);
        repo.deleteById(id);
}


    public List<GradesDto> getAll() {

        return repo.findAll()
                .stream()
                .map(gradesMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<GradesDto> searchByStudentId(String studentId) {
        return repo.findByStudentId(studentId)
                .stream()
                .map(gradesMapper::toDto)
                .toList();
    }




}
