
package com.example;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class StudentController {

    private List<Student> students = List.of(
            new Student(1,"Sai","CSE"),
            new Student(2,"Sujitha","IT"),
            new Student(3,"Anu","ECE")
    );

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id){

        if(id <= 0){
            throw new InvalidInputException("ID must be positive");
        }

        return students.stream()
                .filter(s -> s.getId()==id)
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException("Student ID "+id+" not found"));
    }

}
