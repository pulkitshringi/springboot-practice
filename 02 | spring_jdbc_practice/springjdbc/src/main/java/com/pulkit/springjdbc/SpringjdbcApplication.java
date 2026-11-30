package com.pulkit.springjdbc;

import com.pulkit.springjdbc.model.Student;
import com.pulkit.springjdbc.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringjdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringjdbcApplication.class, args);
		Student student = context.getBean(Student.class);
		StudentService service = context.getBean(StudentService.class);

		System.out.println("adding a new student in table ->");
		student.setRollNo(1);
		student.setName("sophy");
		student.setMarks(1000);
		service.addStudent(student);

		System.out.println("getting single value from table ->");
		int rollNo = 1;
		student = service.getStudent(rollNo);
		System.out.println(student.getRollNo() + " " + student.getName() + " " + student.getMarks());

		System.out.println("getting all students from table ->");
		List<Student> studentList = service.getAllStudents();
		System.out.println(studentList);
	}

}
