// src/main/java/com/pulkit/springjdbc/repository/StudentRepository.java
package com.pulkit.springjdbc.repository;

import com.pulkit.springjdbc.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {
    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // repo to save single value in table
    public void save(Student student) {
        String sql = "insert into Students VALUES (?, ?, ?)";
        jdbc.update(sql, student.getRollNo(), student.getName(), student.getMarks());
        System.out.println("Added Student");
    }

// repo to get one value from table
    public Student findByRollNo(int rollNo) {
        String sql = "select * from Students where rollNo = ?";
        return jdbc.queryForObject(sql, (rs, rowNum) ->{
            Student s1 = new Student();
            s1.setRollNo(rs.getInt("rollNo"));
            s1.setName(rs.getString("name"));
            s1.setMarks(rs.getInt("marks"));
            return s1;
        }, rollNo);
    }

    // repo to get all data from table
    public List<Student> findAll() {
        String sql = "select * from Students";
        return jdbc.query(sql, (rs, rowNum) -> {
            Student s1 = new Student();
            s1.setRollNo(rs.getInt("rollNo"));
            s1.setName(rs.getString("name"));
            s1.setMarks(rs.getInt("marks"));
            return s1;
        });
    }


}
