package com.example.onlinecourses.service;

import com.example.onlinecourses.model.*;

public interface UserService {
    User login(String username, String password);
    User register(User user);
    Enrollment requestEnrollment(Long userId, Long courseId);
    Submission submitAssignment(Long userId, Long assignmentId, Submission submission);
    Grade viewGrade(Long userId, Long courseId);
}

