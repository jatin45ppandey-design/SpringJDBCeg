package com.jatin.SpringJDBCeg;
import com.jatin.SpringJDBCeg.model.Student;
import com.jatin.SpringJDBCeg.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbCegApplication {

	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(SpringJdbCegApplication.class, args);
		Student student=  context.getBean(Student.class);
		student.setAge(21);
		student.setName("Jatin");
		student.setRollNo(135);
        StudentService studentService = context.getBean(StudentService.class);
		studentService.addStudent(student);
        List<Student> students =studentService.getStudents(student);
		System.out.println(students);
	}

}
