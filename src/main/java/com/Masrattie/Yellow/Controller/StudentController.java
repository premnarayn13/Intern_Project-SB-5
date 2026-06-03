package com.Masrattie.Yellow.Controller;


import com.Masrattie.Yellow.Model.Student;
import com.Masrattie.Yellow.Service.StudentService;
import org.hibernate.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService s;

    @GetMapping("students")
    public List<Student> getAllStudents(){
        return s.getAllStudentData();
    }

    @PostMapping("students")
    public String addStudent(@RequestBody Student std){
        s.addStudent(std);
        return "Successfully added to the DataBase";
    }

    @GetMapping("students/{rno}")
    public Student getStudentByRollNo(@PathVariable("rno") int rollno ){
        return s.getStudnetByRollNo(rollno);
    }

    @PutMapping("students")
    public String updateStudent(@RequestBody Student std){
        s.updateStudent(std);
        return "Succesfully updated";
    }
    @DeleteMapping("students")
    public String deleteAllStudents(){
        s.deleteAllstudents();
        return "Delete all Student Data Successfully";
    }

    @DeleteMapping("students/{rno}")
    public String deleteStudentById(@PathVariable("rno") int roll){
        s.deleteStudentById(roll);
        return "Deleted the  Student with roll no : "+roll+" successfully by ID ";
    }

    @GetMapping("students/custom")
    public List<Student> getStudentByGenderAndTech(@Param("gender") String gender, @Param("tech") String tech){
        return s.getAllStudentByGenderAndTech(gender, tech);
    }

    @GetMapping("studentsTechnology/{tech}")
    public List<Student> getStudentByTech(@PathVariable("tech") String tech){
        return s.getStudentByTech(tech);
    }

    @PostMapping("students/filter")
    public List<Student> getStudnetByGenAndTech(
            @Param("gender") String gender,
            @Param("tech") String tech
    ){
        return s.getStudentByGenAndTech(gender, tech);
    }


    //jpql
    @GetMapping("students/name")
    public List<Student> getStudentByName(){//@PathVariable("name") String name){
        return s.getStudentByName();//name);
    }

}
