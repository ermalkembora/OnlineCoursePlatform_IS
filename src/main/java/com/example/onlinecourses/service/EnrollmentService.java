package com.example.onlinecourses.service;

import com.example.onlinecourses.model.Enrollment;

public interface EnrollmentService {
    Enrollment enroll(Enrollment enrollment);
    Enrollment updateStatus(Long enrollmentId, Enrollment enrollment);
    void cancelEnrollment(Long enrollmentId);
}
