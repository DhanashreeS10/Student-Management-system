package com.example.student_management.service;

import com.example.student_management.dto.StudentRequestDTO;
import com.example.student_management.dto.StudentResponseDTO;
import com.example.student_management.entity.Student;
import com.example.student_management.exception.EmailAlreadyExistsException;
import com.example.student_management.exception.StudentNotFoundException;
import com.example.student_management.repository.StudentRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;

    public StudentService(StudentRepository repository,
            BCryptPasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    // Create Student
    public StudentResponseDTO saveStudent(StudentRequestDTO dto) {

        if (repository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        Student student = new Student();

        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setEmail(dto.getEmail());
        student.setcourse(dto.getCourse());
        student.setPassword(passwordEncoder.encode(dto.getPassword()));

        Student savedStudent = repository.save(student);

        return mapToResponse(savedStudent);
    }

    // Get All Students
    public List<StudentResponseDTO> getAllStudents() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Get Student By ID
    public StudentResponseDTO getStudentById(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        return mapToResponse(student);
    }

    // Update Student
    public StudentResponseDTO updateStudent(int id, StudentRequestDTO dto) {

        Student existing = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        // Check duplicate email only if email is changed
        if (!existing.getEmail().equals(dto.getEmail())
                && repository.existsByEmail(dto.getEmail())) {

            throw new EmailAlreadyExistsException("Email already exists");
        }

        existing.setName(dto.getName());
        existing.setAge(dto.getAge());
        existing.setEmail(dto.getEmail());
        existing.setcourse(dto.getCourse());

        // Update password only if provided
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        Student updatedStudent = repository.save(existing);

        return mapToResponse(updatedStudent);
    }

    // Delete Student
    public void deleteStudent(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        repository.delete(student);
    }

    // Student Count
    public long getStudentCount() {
        return repository.count();
    }

    // Check Student Exists
    public boolean studentExists(int id) {
        return repository.existsById(id);
    }

    // Get Multiple Students
    public List<StudentResponseDTO> getStudentsByIds(List<Integer> ids) {

        return repository.findAllById(ids)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Convert Entity to Response DTO
    private StudentResponseDTO mapToResponse(Student student) {

        StudentResponseDTO response = new StudentResponseDTO();

        response.setId(student.getId());
        response.setName(student.getName());
        response.setAge(student.getAge());
        response.setEmail(student.getEmail());
        response.setCourse(student.getCourse());

        return response;
    }

    public StudentResponseDTO getStudentByEmail(String email) {

        Student student = repository.findByEmail(email)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with email: " + email));

        return mapToResponse(student);
    }

    public List<StudentResponseDTO> getStudentsByCourse(String course) {

        return repository.findByCourse(course)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<StudentResponseDTO> getStudentsOlderThan(int age) {

        return repository.findByAgeGreaterThan(age)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<StudentResponseDTO> searchStudentsByName(String name) {

        return repository.findByNameContaining(name)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<StudentResponseDTO> saveStudents(List<StudentRequestDTO> dtos) {

        List<Student> students = new ArrayList<>();

        for (StudentRequestDTO dto : dtos) {

            if (repository.existsByEmail(dto.getEmail())) {
                throw new EmailAlreadyExistsException(
                        "Email already exists: " + dto.getEmail());
            }

            Student student = new Student();

            student.setName(dto.getName());
            student.setAge(dto.getAge());
            student.setEmail(dto.getEmail());
            student.setcourse(dto.getCourse());
            student.setPassword(passwordEncoder.encode(dto.getPassword()));

            students.add(student);
        }

        List<Student> savedStudents = repository.saveAll(students);

        return savedStudents.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Pagination and Sorting
    public Page<StudentResponseDTO> getStudentsWithPagination(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repository.findAll(pageable)
                .map(this::mapToResponse);
    }
}