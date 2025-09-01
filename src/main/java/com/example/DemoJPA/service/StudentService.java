package com.example.DemoJPA.service;

import com.example.DemoJPA.model.Student;
import com.example.DemoJPA.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public List<Student> getstudents() {
       return studentRepo.findAll();
    }

    public Student addstudents(Student student) {
        return studentRepo.save(student);
    }

    public Student updatestudents(Student student) {
        return studentRepo.save(student);
    }
}
