package com.Masrattie.Yellow.Service;

import com.Masrattie.Yellow.Model.Student;
import com.Masrattie.Yellow.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo rp;

    public List<Student> getAllStudentData() {
        return rp.findAll();
    }

    public void addStudent(Student std) {
        rp.save(std);
    }

    public Student getStudnetByRollNo(int roll) {
        return rp.findById(roll).orElse(new Student());
    }

    public void updateStudent(Student std) {
        rp.save(std);
    }

    public void deleteAllstudents() {
        rp.deleteAll();
    }

    public void deleteStudentById(int roll) {
        rp.deleteById(roll);
    }


    public List<Student> getAllStudentByGenderAndTech(String gender, String tech) {
        return rp.findByGenderAndTech(gender,tech);
    }

    public List<Student> getStudentByTech(String tech) {
        return rp.findByTech(tech);
    }

    
    public List<Student> getStudentByGenAndTech(String gender, String tech) {
        return rp.findByGenAndTech(gender,tech);

    }


    public List<Student> getStudentByName(){//String name) {
        return rp.findByName();
    }
}
