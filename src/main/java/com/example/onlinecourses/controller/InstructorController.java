package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.*;
import com.example.onlinecourses.service.InstructorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService service;

    public InstructorController(InstructorService service) {
        this.service = service;
    }

    @PostMapping("/{instructorId}/courses")
    public Course createCourse(@PathVariable Long instructorId, @RequestBody Course course) {
        return service.createCourse(instructorId, course);
    }

    @GetMapping("/{instructorId}/students")
    public List<User> manageStudents(@PathVariable Long instructorId) {
        return service.manageStudents(instructorId);
    }

    @PostMapping("/{instructorId}/submissions/{submissionId}/grade")
    public Grade gradeSubmission(@PathVariable Long instructorId,
                                 @PathVariable Long submissionId,
                                 @RequestBody Grade grade) {
        return service.gradeSubmission(instructorId, submissionId, grade);
    }

    @PostMapping("/{instructorId}/courses/{courseId}/materials")
    public CourseMaterial uploadMaterial(@PathVariable Long instructorId,
                                         @PathVariable Long courseId,
                                         @RequestBody CourseMaterial material) {
        return service.uploadMaterial(instructorId, courseId, material);
    }
}
