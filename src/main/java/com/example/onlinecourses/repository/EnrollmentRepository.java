package com.example.onlinecourses.repository;

import com.example.onlinecourses.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // optional, but can help
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
}
