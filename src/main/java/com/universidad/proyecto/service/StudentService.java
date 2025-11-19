package com.universidad.proyecto.service;

import com.universidad.proyecto.model.Student;
import com.universidad.proyecto.exception.StudentNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {

    private Map<Long, Student> db = new HashMap<>();
    private Long id = 1L;

    public Student create(Student s){
        s.setId(id++);
        db.put(s.getId(), s);
        return s;
    }

    public List<Student> getAll(){
        return new ArrayList<>(db.values());
    }

    public Student getById(Long i){
        Student s = db.get(i);
        if(s == null) throw new StudentNotFoundException("No existe estudiante con id: " + i);
        return s;
    }

    public Student update(Long i, Student n){
        Student s = getById(i);
        s.setFirstName(n.getFirstName());
        s.setLastName(n.getLastName());
        s.setEmail(n.getEmail());
        return s;
    }

    public void delete(Long i){
        if(!db.containsKey(i)) throw new StudentNotFoundException("No existe estudiante con id: " + i);
        db.remove(i);
    }
}
