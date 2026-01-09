package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Submission;
import com.example.onlinecourses.service.SubmissionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/submissions")
public class SubmissionController {

    private final SubmissionService service;

    public SubmissionController(SubmissionService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public Submission upload(@RequestBody Submission submission) {
        return service.upload(submission);
    }
}
