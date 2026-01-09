package com.example.onlinecourses.service;

import com.example.onlinecourses.model.*;

import java.util.List;

public interface InstructorService {
    Course createCourse(Long instructorId, Course course);
    List<User> manageStudents(Long instructorId);
    Grade gradeSubmission(Long instructorId, Long submissionId, Grade grade);
    CourseMaterial uploadMaterial(Long instructorId, Long courseId, CourseMaterial material);
}
