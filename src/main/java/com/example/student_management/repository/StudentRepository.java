package com.example.student_management.repository;

import com.example.student_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    boolean existsByEmail(String email);

    Optional<Student> findByEmail(String email);

    List<Student> findByCourse(String course);

    List<Student> findByAgeGreaterThan(int age);

    List<Student> findByNameContaining(String name);
}