package com.example.DemoJPA.controller;


import com.example.DemoJPA.model.Student;
import com.example.DemoJPA.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/students")
    public List<Student> getstudents(){
        return studentService.getstudents();
    }

    @PostMapping("/students")
    public String addstudents(@RequestBody Student student){
        studentService.addstudents(student);
        return "added..";
    }

    @PutMapping("/students")
    public String updatestudents(@RequestBody Student student){
        studentService.updatestudents(student);
        return "Updated..";
    }
}
