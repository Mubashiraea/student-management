package com.example.student.management.Repository;

import com.example.student.management.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import javax.swing.text.html.parser.Entity;
import java.util.List;

public interface Repository extends JpaRepository<Student,Integer> {

}//write completely as Integer and not int
