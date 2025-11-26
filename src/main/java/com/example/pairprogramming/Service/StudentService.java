package com.example.pairprogramming.service;

import com.example.pairprogramming.domain.Student;
import com.example.pairprogramming.domain.StudentRequest;
import com.example.pairprogramming.entity.StudentEntity;
import com.example.pairprogramming.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Student addStudent(StudentRequest request) {

        StudentEntity entity = new StudentEntity();
        entity.setName(request.getName());
        entity.setNim(request.getNim());
        entity.setAddress(request.getAddress());

        studentRepository.save(entity);

        return mapToDTO(entity);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private Student mapToDTO(StudentEntity entity) {
        return new Student(
                entity.getId(),
                entity.getName(),
                entity.getNim(),
                entity.getAddress()
        );
    }
}
