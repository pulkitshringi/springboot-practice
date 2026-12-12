// com/pulkit/learning/LearningApplication.java
package com.pulkit.learning;

import com.pulkit.learning.model.Student;
import com.pulkit.learning.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class LearningApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LearningApplication.class, args);

		Student student1 = context.getBean(Student.class);
		student1.setName("pooki");
		student1.setRollNo(42);
		student1.setMarks(100);

		Student student2 = context.getBean(Student.class);
		student2.setName("sophy<3");
		student2.setRollNo(1);
		student2.setMarks(1000);

		StudentService service = context.getBean(StudentService.class);
//		service.saveStudent(student1);
//		service.saveStudent(student2);

//        List<Student> studentList = service.getAllStudents();
//		System.out.println(studentList);

//		Optional<Student> stud = service.getOneStudent(1414);
//		System.out.println(stud);
//		System.out.println(stud.orElse(new Student())); // return empty student if id doesn't exist

//		Student pulkit = service.findName("pooki");
//		System.out.println(pulkit);

//		Student studs = service.findByGoodMarks(200);
//		System.out.println(studs);

		student1.setMarks(500);
		service.deleteStudent(student1);
	}

}
