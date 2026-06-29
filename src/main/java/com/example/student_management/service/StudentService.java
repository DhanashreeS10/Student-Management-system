package com.example.student_management.service;

import com.example.student_management.entity.Student;
import com.example.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Create
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // Read All
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Read By Id
    public Student getStudentById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Update
    public Student updateStudent(Student student) {
        return repository.save(student);
    }

    // Delete
    public void deleteStudent(int id) {
        repository.deleteById(id);
    }
}