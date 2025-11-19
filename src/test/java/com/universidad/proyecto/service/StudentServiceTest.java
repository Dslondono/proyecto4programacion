package com.universidad.proyecto.service;

import com.universidad.proyecto.model.Student;
import com.universidad.proyecto.exception.StudentNotFoundException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentServiceTest {

    @Test
    void testCreate(){
        StudentService s = new StudentService();
        Student st = new Student();
        st.setFirstName("Ana");
        Student r = s.create(st);
        assertNotNull(r.getId());
    }

    @Test
    void testNotFound(){
        StudentService s = new StudentService();
        assertThrows(StudentNotFoundException.class, () -> s.getById(99L));
    }
}
