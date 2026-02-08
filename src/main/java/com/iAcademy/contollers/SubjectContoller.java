package com.iAcademy.contollers;

import com.iAcademy.Document.Subject;
import com.iAcademy.Service.SubjectService;
import com.iAcademy.dtos.SubjectDto;
import org.apache.catalina.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/subject")
public class SubjectContoller {
    private final SubjectService service;
    public SubjectContoller(SubjectService service){
        this.service=service;
    }
    @PostMapping
    public Subject create(@RequestBody Subject subject) {
        return service.create(subject);
    }
    @GetMapping("/{id}")
    public Subject read(@PathVariable String id) {
        return service.read(id);
    }

    @GetMapping
    public List<SubjectDto> getAll(){
        return  service.getAll();
    }

    @PutMapping("/{id}")
    public Subject update(@PathVariable String id, @RequestBody Subject subject) {
        return service.update(id,(subject));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
    @GetMapping("/search")
    public List<SubjectDto> searchByName(
            @RequestParam String name
    ) {
        return service.searchByName(name);
    }



}
