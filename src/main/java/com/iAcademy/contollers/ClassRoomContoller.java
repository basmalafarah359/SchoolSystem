package com.iAcademy.contollers;

import com.iAcademy.Document.ClassRoom;
import com.iAcademy.Service.ClassRoomService;
import com.iAcademy.dtos.ClassRoomDto;
import org.apache.catalina.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grades")
public class ClassRoomContoller {

   private final ClassRoomService service;

   public ClassRoomContoller(ClassRoomService service){
       this.service=service;

   }
    @PostMapping
    public ClassRoom create(@RequestBody ClassRoom classRoom){

       return service.create(classRoom);
    }
@GetMapping("/{id}")
    public ClassRoomDto getById(@PathVariable String id){
    return service.getById(id);
}

@GetMapping
    public List<ClassRoomDto> getAll(){
       return service.getAll();
}
    @PutMapping("/{id}")
    public ClassRoom update(@PathVariable String id, @RequestBody ClassRoom classRoom) {
        return service.update(id, classRoom);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
    @GetMapping("/search")
    public List<ClassRoomDto> searchBySubjectId( @RequestParam String subjectId)
    {

        return service.searchBySubjectId(subjectId);
    }





    }





