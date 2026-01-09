package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.Enrollment;
import com.example.onlinecourses.repository.EnrollmentRepository;
import com.example.onlinecourses.service.EnrollmentService;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepo;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepo) {
        this.enrollmentRepo = enrollmentRepo;
    }

    @Override
    public Enrollment enroll(Enrollment enrollment) {
        return enrollmentRepo.save(enrollment);
    }

    @Override
    public Enrollment updateStatus(Long enrollmentId, Enrollment enrollment) {
        enrollment.setId(enrollmentId);
        return enrollmentRepo.save(enrollment);
    }

    @Override
    public void cancelEnrollment(Long enrollmentId) {
        enrollmentRepo.deleteById(enrollmentId);
    }
}
