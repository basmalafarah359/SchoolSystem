package com.iAcademy.Service;

import com.iAcademy.Document.ClassRoom;
import com.iAcademy.Document.Subject;
import com.iAcademy.Repositories.ClassRoomRepository;
import com.iAcademy.dtos.ClassRoomDto;
import com.iAcademy.exceptions.ResourceNotFoundException;
import com.iAcademy.mapper.ClassRoomMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ClassRoomService {

    private final ClassRoomRepository repo;
public final ClassRoomMapper classRoomMapper;


    public ClassRoom read(String id) {
        return repo.findById(id).orElseThrow(()
                -> new ResourceNotFoundException("ClassRoom with id " + id + " not found"));
    }
    public ClassRoomDto getById(String id) {
        return classRoomMapper.toDto(read(id));
    }





    public ClassRoom update(String id, ClassRoom newClassRoom) {
        ClassRoom old = read(id);
        old.setName(newClassRoom.getName());
        old.setStudentId(newClassRoom.getStudentId());
        old.setSubjectId(newClassRoom.getSubjectId());
        return repo.save(old);
    }
    public ClassRoomDto update(String id, ClassRoomDto dto) {
        ClassRoom old = read(id);
        classRoomMapper.updateFromDto(dto, old);
        return classRoomMapper.toDto(repo.save(old));
    }



    public void delete(String id) {
        read(id);
        repo.deleteById(id);
    }

    public ClassRoom create(ClassRoom classRoom) {
       return repo.save(classRoom);
    }
    public ClassRoomDto create(ClassRoomDto dto) {
        ClassRoom classRoom = classRoomMapper.toEntity(dto);
        return classRoomMapper.toDto(repo.save(classRoom));
    }



    public List<ClassRoomDto> getAll() {


        return repo.findAll()
                .stream()
                .map(classRoomMapper::toDto)
                .collect(Collectors.toList());
    }


    public List<ClassRoomDto> searchBySubjectId(String subjectId) {
        return repo.findBySubjectId(subjectId)
                .stream()
                .map(classRoomMapper::toDto)
                .toList();
    }




    }







