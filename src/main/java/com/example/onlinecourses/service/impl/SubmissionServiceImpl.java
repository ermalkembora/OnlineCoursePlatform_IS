package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.Submission;
import com.example.onlinecourses.repository.SubmissionRepository;
import com.example.onlinecourses.service.SubmissionService;
import org.springframework.stereotype.Service;

@Service
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepo;

    public SubmissionServiceImpl(SubmissionRepository submissionRepo) {
        this.submissionRepo = submissionRepo;
    }

    @Override
    public Submission upload(Submission submission) {
        return submissionRepo.save(submission);
    }
}
