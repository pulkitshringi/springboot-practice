// com/pulkit/learning/service/StudentService.java
package com.pulkit.learning.service;

import com.pulkit.learning.model.Student;
import com.pulkit.learning.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    StudentRepo repo;
    public void saveStudent(Student student) {
        repo.save(student);  // coming from Spring Data JPA
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Optional<Student> getOneStudent(int id) {
        return repo.findById(id);
    }

    public Student findByGoodMarks(int marks) {
        return repo.findByMarksGreaterThan(marks);
    }

    public void deleteStudent(Student student1) {
        repo.delete(student1);

    }
}
