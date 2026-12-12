// com/pulkit/learning/repository/StudentRepo.java
package com.pulkit.learning.repository;

import com.pulkit.learning.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

    Student findByMarksGreaterThan(int marks);

}
