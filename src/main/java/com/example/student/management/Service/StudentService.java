package com.example.student.management.Service;

import com.example.student.management.Entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
     Student saveStudent(Student student);
       Student getStudentById(int id);
 Student updateStudent(Student student);
void delete(int id);
}
