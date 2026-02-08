package com.iAcademy.Service;

import com.iAcademy.Document.Subject;
import com.iAcademy.Document.User;
import com.iAcademy.Repositories.SubjectRepository;
import com.iAcademy.dtos.SubjectDto;
import com.iAcademy.dtos.UserDto;
import com.iAcademy.exceptions.ResourceNotFoundException;
import com.iAcademy.mapper.SubjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

@Service
@RequiredArgsConstructor
public class SubjectService {
    private final SubjectRepository repo;
    private final SubjectMapper subjectMapper;


    public Subject create(Subject Subject) {
        return repo.save(Subject);
    }

    public SubjectDto create(SubjectDto dto) {
        Subject subject = subjectMapper.toEntity(dto);
        Subject saved = repo.save(subject);
        return subjectMapper.toDto(saved);
    }


    public Subject read(String id) {
        return repo.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException("Subject with id " + id + " not found"));

    }

    public SubjectDto getById(String id) {
        Subject subject = read(id);
        return subjectMapper.toDto(subject);
    }


    public Subject update(String id, Subject newSubject) {
        Subject old = read(id);
        old.setName(newSubject.getName());
        old.setTeacherId(newSubject.getTeacherId());
        old.setTotalGrade(newSubject.getTotalGrade());

        return repo.save(old);

    }

    public SubjectDto update(String id, SubjectDto dto) {
        Subject old = read(id);
        subjectMapper.updateFromDto(dto, old);
        return subjectMapper.toDto(repo.save(old));
    }


    public void delete(String id) {
        read(id);
        repo.deleteById(id);
    }



           public List<SubjectDto> getAll() {

               return repo.findAll()
                .stream()
                .map(subjectMapper::toDto)
                .toList();
    }

    public List<SubjectDto> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name)
                .stream()
                .map(subjectMapper::toDto)
                .toList();
    }



    }








