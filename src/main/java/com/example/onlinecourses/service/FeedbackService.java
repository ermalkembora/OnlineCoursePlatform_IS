package com.example.onlinecourses.service;

import com.example.onlinecourses.model.Feedback;

public interface FeedbackService {
    Feedback addFeedback(Feedback feedback);
    void deleteFeedback(Long feedbackId);
}
