package com.example.student_management.controller;

import com.example.student_management.dto.StudentRequestDTO;
import com.example.student_management.dto.StudentResponseDTO;
import com.example.student_management.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    // Constructor Injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Create Student
    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(
            @Valid @RequestBody StudentRequestDTO studentRequestDTO) {

        StudentResponseDTO savedStudent = studentService.saveStudent(studentRequestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedStudent);
    }

    // Get All Students
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get Student By ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(
            @PathVariable int id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id));
    }

    // Update Student
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable int id,
            @Valid @RequestBody StudentRequestDTO dto) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, dto));
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable int id) {

        studentService.deleteStudent(id);

        return ResponseEntity.ok("Student deleted successfully");
    }

    // Get Student Count
    @GetMapping("/count")
    public ResponseEntity<Long> getStudentCount() {

        return ResponseEntity.ok(studentService.getStudentCount());
    }

    // Check If Student Exists
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> studentExists(
            @PathVariable int id) {

        return ResponseEntity.ok(
                studentService.studentExists(id));
    }

    // Get Multiple Students By IDs
    @PostMapping("/multiple")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByIds(
            @RequestBody List<Integer> ids) {

        return ResponseEntity.ok(
                studentService.getStudentsByIds(ids));
    }
}