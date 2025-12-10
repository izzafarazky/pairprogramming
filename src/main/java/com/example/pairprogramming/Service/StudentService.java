package com.example.pairprogramming.Service;

import com.example.pairprogramming.Domain.Student;
import com.example.pairprogramming.Domain.StudentRequest;
import com.example.pairprogramming.Entity.StudentEntity;
import com.example.pairprogramming.Repository.StudentRepository;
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
        entity.setFullname(request.getFullname());
        entity.setNim(request.getNim());
        entity.setAddress(request.getAddress());
        entity.setDob(request.getDob());   // ← FIX: Harus camelCase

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
                entity.getFullname(),
                entity.getNim(),
                entity.getAddress()
        );
    }
}
