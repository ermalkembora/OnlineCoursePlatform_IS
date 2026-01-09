package com.example.onlinecourses.service;

import com.example.onlinecourses.model.*;

import java.util.List;

public interface CourseService {
    Course createCourse(Course course);
    List<Course> getAllCourses();

    Assignment addAssignment(Long courseId, Assignment assignment);

    CourseMaterial updateMaterial(Long courseId, Long materialId, CourseMaterial material);

    Certificate generateCertificate(Long courseId);

    Course addStudent(Long courseId, Long studentId);

    Course removeStudent(Long courseId, Long studentId);
}
