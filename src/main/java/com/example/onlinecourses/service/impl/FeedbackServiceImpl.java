package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.Feedback;
import com.example.onlinecourses.repository.FeedbackRepository;
import com.example.onlinecourses.service.FeedbackService;
import org.springframework.stereotype.Service;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepository feedbackRepo;

    public FeedbackServiceImpl(FeedbackRepository feedbackRepo) {
        this.feedbackRepo = feedbackRepo;
    }

    @Override
    public Feedback addFeedback(Feedback feedback) {
        return feedbackRepo.save(feedback);
    }

    @Override
    public void deleteFeedback(Long feedbackId) {
        feedbackRepo.deleteById(feedbackId);
    }
}
