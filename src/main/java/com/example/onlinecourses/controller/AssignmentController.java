package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Assignment;
import com.example.onlinecourses.service.AssignmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assignments")
public class AssignmentController {

    private final AssignmentService service;

    public AssignmentController(AssignmentService service) {
        this.service = service;
    }

    @PostMapping
    public Assignment create(@RequestBody Assignment assignment) {
        return service.create(assignment);
    }

    @PutMapping("/{assignmentId}")
    public Assignment update(@PathVariable Long assignmentId, @RequestBody Assignment assignment) {
        return service.update(assignmentId, assignment);
    }
}
