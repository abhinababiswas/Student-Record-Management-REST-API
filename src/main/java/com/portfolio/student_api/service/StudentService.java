package com.portfolio.student_api.service;

import com.portfolio.student_api.model.Student;
import com.portfolio.student_api.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private StudentRepository repository;
    public StudentService(StudentRepository repository){
        this.repository=repository;
    }

    public List<Student> getAllStudents(){
        return repository.getAllStudents();
    }
}
