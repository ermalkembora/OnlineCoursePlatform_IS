package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.Assignment;
import com.example.onlinecourses.repository.AssignmentRepository;
import com.example.onlinecourses.service.AssignmentService;
import org.springframework.stereotype.Service;

@Service
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepo;

    public AssignmentServiceImpl(AssignmentRepository assignmentRepo) {
        this.assignmentRepo = assignmentRepo;
    }

    @Override
    public Assignment create(Assignment assignment) {
        return assignmentRepo.save(assignment);
    }

    @Override
    public Assignment update(Long assignmentId, Assignment assignment) {
        assignment.setId(assignmentId);
        return assignmentRepo.save(assignment);
    }
}
