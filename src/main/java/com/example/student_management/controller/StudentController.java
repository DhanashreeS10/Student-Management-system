package com.example.student_management.controller;

import com.example.student_management.ApiResponse.ApiResponse;
import com.example.student_management.dto.StudentRequestDTO;
import com.example.student_management.dto.StudentResponseDTO;
import com.example.student_management.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.data.domain.Page;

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
    public ResponseEntity<ApiResponse<StudentResponseDTO>> createStudent(@Valid @RequestBody StudentRequestDTO dto) {

        StudentResponseDTO student = studentService.saveStudent(dto);

        ApiResponse<StudentResponseDTO> response = new ApiResponse<>(
                true,
                "Student created successfully", student);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Post student with bulk
    @PostMapping("/bulk")
    public ResponseEntity<List<StudentResponseDTO>> saveStudents(
            @Valid @RequestBody List<StudentRequestDTO> students) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.saveStudents(students));
    }

    // Get All Students
    @GetMapping
    public ResponseEntity<ApiResponse<Page<StudentResponseDTO>>> getStudents(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "asc") String direction) {

        Page<StudentResponseDTO> students = studentService.getStudentsWithPagination(
                page,
                size,
                sortBy,
                direction);

        ApiResponse<Page<StudentResponseDTO>> response = new ApiResponse<>(
                true,
                "Students fetched successfully",
                students);

        return ResponseEntity.ok(response);
    }

    // Get Student By ID
    @GetMapping("/{id: \\d+}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> getStudentById(@PathVariable int id) {

        StudentResponseDTO student = studentService.getStudentById(id);

        ApiResponse<StudentResponseDTO> response = new ApiResponse<>(true, "Student fetched successfully", student);

        return ResponseEntity.ok(response);
    }

    // Update Student
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> updateStudent(
            @PathVariable int id,
            @Valid @RequestBody StudentRequestDTO dto) {

        StudentResponseDTO student = studentService.updateStudent(id, dto);

        ApiResponse<StudentResponseDTO> response = new ApiResponse<>(true, "Student updated successfully", student);

        return ResponseEntity.ok(response);
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteStudent(@PathVariable int id) {

        studentService.deleteStudent(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Student deleted successfully",
                null);

        return ResponseEntity.ok(response);
    }

    // Get Student Count
    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> getStudentCount() {

        ApiResponse<Long> response = new ApiResponse<>(true, "Student count fetched", studentService.getStudentCount());

        return ResponseEntity.ok(response);
    }

    // Check If Student Exists
    @GetMapping("/exists/{id}")
    public ResponseEntity<ApiResponse<Boolean>> studentExists(
            @PathVariable int id) {

        ApiResponse<Boolean> response = new ApiResponse<>(true, "Student existence checked",
                studentService.studentExists(id));

        return ResponseEntity.ok(response);
    }

    // Get Multiple Students By IDs
    @PostMapping("/multiple")
    public ResponseEntity<ApiResponse<List<StudentResponseDTO>>> getStudentsByIds(
            @RequestBody List<Integer> ids) {

        List<StudentResponseDTO> students = studentService.getStudentsByIds(ids);

        ApiResponse<List<StudentResponseDTO>> response = new ApiResponse<>(true, "Students fetched successfully",
                students);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<StudentResponseDTO> getStudentByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                studentService.getStudentByEmail(email));
    }

    @GetMapping("/course/{course}")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByCourse(
            @PathVariable String course) {

        return ResponseEntity.ok(
                studentService.getStudentsByCourse(course));
    }

    @GetMapping("/age/{age}")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsOlderThan(
            @PathVariable int age) {

        return ResponseEntity.ok(
                studentService.getStudentsOlderThan(age));
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<List<StudentResponseDTO>> searchStudentsByName(
            @PathVariable String name) {

        return ResponseEntity.ok(
                studentService.searchStudentsByName(name));
    }

}