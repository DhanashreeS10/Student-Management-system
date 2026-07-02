package com.example.student_management.service;

import com.example.student_management.entity.Student;
import com.example.student_management.exception.EmailAlreadyExistsException;
import com.example.student_management.exception.StudentNotFoundException;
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

        if (repository.existsByEmail(student.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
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
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    // Update
    public Student updateStudent(int id, Student newStudent) {

        Student existing = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        // Check duplicate email only if email is changed
        if (!existing.getEmail().equals(newStudent.getEmail())
                && repository.existsByEmail(newStudent.getEmail())) {

            throw new EmailAlreadyExistsException("Email already exists");
        }

        existing.setName(newStudent.getName());
        existing.setAge(newStudent.getAge());
        existing.setEmail(newStudent.getEmail());

        return repository.save(existing);
    }

    // delete
    public void deleteStudent(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found" + id));

        repository.delete(student);
    }

    public long getStudentCount() {
        return repository.count();
    }

    // Check Student Exists
    public boolean studentExists(int id) {

        return repository.existsById(id);
    }

    // Get Multiple Students
    public List<Student> getStudentsByIds(List<Integer> ids) {

        return repository.findAllById(ids);
    }
}