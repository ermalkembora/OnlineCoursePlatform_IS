package com.example.onlinecourses.repository;

import com.example.onlinecourses.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    // Example custom query to find submission by user and course (optional)
    Optional<Submission> findByUserIdAndAssignmentCourseId(Long userId, Long courseId);
}
