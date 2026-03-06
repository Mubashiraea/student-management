package com.example.student.management;

import com.example.student.management.Entity.Student;
import com.example.student.management.Repository.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementApplication implements CommandLineRunner {
	@Autowired
	private Repository repository;
	@Override
	public void run(String... args) throws Exception {
		Student student=new Student("Mubashira","EA","abc@gmail.com");
		repository.save(student);
		Student student2=new Student("Muzayina","EA","def@gmail.com");
		repository.save(student2);
		Student student3=new Student("Rasiya","AA","abcd@gmail.com");
		repository.save(student3);
		Student student4=new Student("Ameer","EA","abc@gmail.com");
		repository.save(student4);

	}

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementApplication.class, args);
	}

}
