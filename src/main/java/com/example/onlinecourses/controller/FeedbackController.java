package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Feedback;
import com.example.onlinecourses.service.FeedbackService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feedbacks")
public class FeedbackController {

    private final FeedbackService service;

    public FeedbackController(FeedbackService service) {
        this.service = service;
    }

    @PostMapping
    public Feedback addFeedback(@RequestBody Feedback feedback) {
        return service.addFeedback(feedback);
    }

    @DeleteMapping("/{feedbackId}")
    public void deleteFeedback(@PathVariable Long feedbackId) {
        service.deleteFeedback(feedbackId);
    }
}
