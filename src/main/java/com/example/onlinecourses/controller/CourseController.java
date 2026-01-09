package com.example.onlinecourses.controller;


import com.example.onlinecourses.model.*;
import com.example.onlinecourses.service.CourseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    public Course create(@RequestBody Course course) {
        return service.createCourse(course);
    }

    @GetMapping
    public List<Course> getAll() {
        return service.getAllCourses();
    }

    @PostMapping("/{courseId}/assignments")
    public Assignment addAssignment(@PathVariable Long courseId, @RequestBody Assignment assignment) {
        return service.addAssignment(courseId, assignment);
    }

    @PutMapping("/{courseId}/materials/{materialId}")
    public CourseMaterial updateMaterial(@PathVariable Long courseId,
                                         @PathVariable Long materialId,
                                         @RequestBody CourseMaterial material) {
        return service.updateMaterial(courseId, materialId, material);
    }

    @GetMapping("/{courseId}/certificate")
    public Certificate generateCertificate(@PathVariable Long courseId) {
        return service.generateCertificate(courseId);
    }

    @PostMapping("/{courseId}/students/{studentId}")
    public Course addStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        return service.addStudent(courseId, studentId);
    }

    @DeleteMapping("/{courseId}/students/{studentId}")
    public Course removeStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        return service.removeStudent(courseId, studentId);
    }
    
}