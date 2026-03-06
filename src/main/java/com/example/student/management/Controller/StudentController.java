package com.example.student.management.Controller;

import com.example.student.management.Entity.Student;
import com.example.student.management.Implement.ServiceImplem;
import com.example.student.management.Repository.Repository;
import com.example.student.management.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
@Autowired
    private StudentService implement;

    public StudentController(StudentService implement) {
        this.implement = implement;
    }

        @GetMapping("/student")                               //url
        public String listStudents(Model model ) {           //Model is an interface for passing the data to the html.model is an object that implements Model interface
        model.addAttribute("students",implement.getAllStudents());//we call the function getallstudent which is implemented in the service layer.these values are stored in "students" object so that we can use this name students to access the values in html
        return "student";                                 //this is the html page
        }

        @GetMapping("student/new")                           //getmapping since there wont be any modification to existing data and is just retrieval of data.
        public String createStudent(Model model){
        Student student=new Student();
        model.addAttribute("student",student);   //Model interface has various methords like addattribute,mergeattribute,addallattribute etc
        return "createStudent";
        }


        @PostMapping("/student")
        public String saveStudent(@ModelAttribute("student")Student student){          //modelAttribute collects and holds the details like mail,name etc from webpage and binds this to Student object.the student inside the modelattribute is the name to access or process the details thats stored in the object in the html.
        implement.saveStudent(student);                                            //without modelAttribute it will be empty.
          return "redirect:/student";
        }

        @GetMapping("/student/edit/{id}")
        public String editStudent(@PathVariable int id,Model model){    //@Pathvariable gets the id from url
        model.addAttribute("student",implement.getStudentById(id));
        return"editStudent";
        }


        @PostMapping("/student/{id}")
        public String updateStudent(@PathVariable int id, @ModelAttribute("student")Student student,Model model){
        Student existing=implement.getStudentById(id);                //not creating a new object .fetching the details thats already present.
        existing.setFirstname(student.getFirstname());
        existing.setLastname(student.getLastname());
        existing.setEmail(student.getEmail());
        implement.updateStudent(existing);
        return"redirect:/student";
        }

       @GetMapping("/student/{id}")
       public String delete(@PathVariable int id){
        implement.delete(id);
        return "redirect:/student";

    }
    }

