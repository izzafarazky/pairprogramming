package com.example.pairprogramming.Controller;

import com.example.pairprogramming.Domain.Student;
import com.example.pairprogramming.Domain.StudentRequest;
import com.example.pairprogramming.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/students")
    public Student addStudent(@RequestBody StudentRequest request) {
        return studentService.addStudent(request);
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}
