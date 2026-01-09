package com.example.onlinecourses.repository;

import com.example.onlinecourses.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface GradeRepository extends JpaRepository<Grade, Long> {

    @Query("""
        SELECT g FROM Grade g 
        WHERE g.submission.user.userId = :userId 
          AND g.submission.assignment.course.id = :courseId
        """)
    Grade findByUserIdAndCourseId(@Param("userId") Long userId, @Param("courseId") Long courseId);
}
