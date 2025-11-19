package com.universidad.proyecto.controller;

import com.universidad.proyecto.model.Student;
import com.universidad.proyecto.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service){
        this.service = service;
    }

    @PostMapping
    public Student create(@RequestBody Student s){
        return service.create(s);
    }

    @GetMapping
    public List<Student> all(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Student one(@PathVariable Long id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student s){
        return service.update(id, s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
