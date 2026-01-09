package com.example.onlinecourses.repository;

import com.example.onlinecourses.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
}
