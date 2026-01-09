package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Enrollment;
import com.example.onlinecourses.service.EnrollmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping
    public Enrollment enroll(@RequestBody Enrollment enrollment) {
        return service.enroll(enrollment);
    }

    @PutMapping("/{enrollmentId}")
    public Enrollment updateStatus(@PathVariable Long enrollmentId, @RequestBody Enrollment enrollment) {
        return service.updateStatus(enrollmentId, enrollment);
    }

    @DeleteMapping("/{enrollmentId}")
    public void cancelEnrollment(@PathVariable Long enrollmentId) {
        service.cancelEnrollment(enrollmentId);
    }
}
