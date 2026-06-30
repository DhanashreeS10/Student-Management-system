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

        if (student.getName() == null || student.getName().isEmpty()) {
            throw new RuntimeException("Student name cannot be empty");
        }

        if (student.getAge() <= 0) {
            throw new RuntimeException("Invalid age");
        }

        return repository.save(student);
    }

    // Read All
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Read By Id
    public Student getStudentById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // Update
    public Student updateStudent(int id, Student newStudent) {

        Student existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setName(newStudent.getName());
        existing.setAge(newStudent.getAge());

        return repository.save(existing);
    }

    public void deleteStudent(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        repository.delete(student);
    }
}