package com.pulkit.learning.service;

import com.pulkit.learning.model.Student;
import com.pulkit.learning.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    StudentRepo repo;
    public void saveStudent(Student student) {
        repo.save(student);
    }
}
