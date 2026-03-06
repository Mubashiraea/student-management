package com.example.student.management.Implement;

import com.example.student.management.Entity.Student;
import com.example.student.management.Repository.Repository;
import com.example.student.management.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ServiceImplem implements StudentService {
@Autowired
private final Repository repository;

public ServiceImplem(Repository repository) {
    this.repository = repository;
    }

    @Override
    public List<Student> getAllStudents(){
 return repository.findAll();
}
@Override
public Student saveStudent(Student student ){
 return repository.save(student);
    }
    @Override
    public Student getStudentById(int id) {
        return repository.findById(id).get();
    }
    @Override
   public Student updateStudent(Student student) {
    return repository.save(student);
    }
    @Override
    public void delete(int id){
    repository.deleteById(id);
    }

}
