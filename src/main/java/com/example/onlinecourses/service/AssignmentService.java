package com.example.onlinecourses.service;

import com.example.onlinecourses.model.Assignment;

public interface AssignmentService {
    Assignment create(Assignment assignment);
    Assignment update(Long assignmentId, Assignment assignment);
}
