// com/pulkit/springjdbc/service/StudentService.java
package com.pulkit.springjdbc.service;

import com.pulkit.springjdbc.model.Student;
import com.pulkit.springjdbc.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepository repo;

    // service to add one student
    public void addStudent(Student student) {
        repo.save(student);
    }

    // service to get one student
    public Student getStudent(int rollNo) {
        return repo.findByRollNo(rollNo);
    }
    // serivce to get all students
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

}
