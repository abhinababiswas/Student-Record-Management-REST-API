package com.portfolio.student_api.repository;

import com.portfolio.student_api.model.Student;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    public List<Student> getAllStudents(){
        List<Student> students=new ArrayList<>();
//        students.add(new Student(1,"Abhinaba","abhi@gmail.com","Java"));
//        students.add(new Student(2,"Rahul","rahul@yahoo.com","Spring Boot"));

        try{
            BufferedReader reader=new BufferedReader(new FileReader("students.txt"));
            String line;

            while((line= reader.readLine())!=null){
                String[] parts=line.split(",");
                int id=Integer.parseInt(parts[0]);
                String name=parts[1];
                String email=parts[2];
                String course=parts[3];

                Student student=new Student(id,name,email,course);
                students.add(student);

            }
            reader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return students;
    }
}
