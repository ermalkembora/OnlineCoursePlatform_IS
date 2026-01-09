package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.*;
import com.example.onlinecourses.repository.*;
import com.example.onlinecourses.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepo;
    private final AssignmentRepository assignmentRepo;
    private final CourseMaterialRepository materialRepo;
    private final UserRepository userRepo;
    private final CertificateRepository certificateRepo;

    public CourseServiceImpl(CourseRepository courseRepo,
                             AssignmentRepository assignmentRepo,
                             CourseMaterialRepository materialRepo,
                             UserRepository userRepo,
                             CertificateRepository certificateRepo) {
        this.courseRepo = courseRepo;
        this.assignmentRepo = assignmentRepo;
        this.materialRepo = materialRepo;
        this.userRepo = userRepo;
        this.certificateRepo = certificateRepo;
    }

    @Override
    public Course createCourse(Course course) {
        return courseRepo.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    @Override
    public Assignment addAssignment(Long courseId, Assignment assignment) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        assignment.setCourse(course);
        return assignmentRepo.save(assignment);
    }

    @Override
public CourseMaterial updateMaterial(Long courseId, Long materialId, CourseMaterial material) {
    CourseMaterial existing = materialRepo.findById(materialId)
            .orElseThrow(() -> new RuntimeException("Material not found"));

    // Update fields on the existing entity
    existing.setTitle(material.getTitle());
    existing.setFileUrl(material.getFileUrl());
    existing.setContent(material.getContent());

    return materialRepo.save(existing);
}

    @Override
    public Certificate generateCertificate(Long courseId) {
        // Simple example, create and save certificate for the course
        Certificate cert = new Certificate();
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        cert.setCourse(course);
       
        // other cert fields...

        return certificateRepo.save(cert);
    }

    @Override
    public Course addStudent(Long courseId, Long studentId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        User student = userRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        course.getStudents().add(student);  // assuming getStudents() returns a collection
        return courseRepo.save(course);
    }

    @Override
    public Course removeStudent(Long courseId, Long studentId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        User student = userRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        course.getStudents().remove(student);
        return courseRepo.save(course);
    }
}
