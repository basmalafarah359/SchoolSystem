package com.iAcademy.contollers;

import com.iAcademy.Document.Grades;
import com.iAcademy.Service.GradesService;
import com.iAcademy.dtos.GradesDto;
import org.apache.catalina.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Grades")
public class GradesContoller {
    private final GradesService service;
    public GradesContoller(GradesService service){
        this.service =service;
    }

@PostMapping
    public Grades creat(@RequestBody Grades grades){
        return service.creat(grades);
}

@GetMapping("/{id}")
    public Grades getById(@PathVariable String id){
        return service.read(id);

}
@GetMapping
    public List<GradesDto> getAll(){
        return service.getAll();
}
@DeleteMapping("/{id}")
    public void delete(@PathVariable String id){
        service.delete(id);
}
    @GetMapping("/search")
    public List<GradesDto> getGradesByStudentId(@RequestParam String studentId) {

        return service.searchByStudentId(studentId);
    }




}
