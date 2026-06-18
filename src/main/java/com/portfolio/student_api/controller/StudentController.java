package com.portfolio.student_api.controller;

import com.portfolio.student_api.model.Student;
import com.portfolio.student_api.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    private StudentService service;

    public StudentController(StudentService service){
        this.service=service;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return service.getAllStudents();
    }
}
