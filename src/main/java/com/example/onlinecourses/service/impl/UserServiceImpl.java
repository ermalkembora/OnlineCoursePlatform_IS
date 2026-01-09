package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.*;
import com.example.onlinecourses.repository.*;
import com.example.onlinecourses.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final CourseRepository courseRepo;
    private final EnrollmentRepository enrollmentRepo;
    private final SubmissionRepository submissionRepo;
    private final GradeRepository gradeRepo;
    private final AssignmentRepository assignmentRepo;

    public UserServiceImpl(UserRepository userRepo,
                           CourseRepository courseRepo,
                           EnrollmentRepository enrollmentRepo,
                           SubmissionRepository submissionRepo,
                           GradeRepository gradeRepo,
                           AssignmentRepository assignmentRepo) {
        this.userRepo = userRepo;
        this.courseRepo = courseRepo;
        this.enrollmentRepo = enrollmentRepo;
        this.submissionRepo = submissionRepo;
        this.gradeRepo = gradeRepo;
        this.assignmentRepo = assignmentRepo;
    }

    @Override
public User login(String email, String password) {
    return userRepo.findByNameAndPassword(email, password);
}


    @Override
    public User register(User user) {
        return userRepo.save(user);
    }

    @Override
    public Enrollment requestEnrollment(Long userId, Long courseId) {
        User user = userRepo.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        Course course = courseRepo.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setUser(user);
        enrollment.setCourse(course);
        enrollment.setStatus("PENDING");  // or your desired default status

        return enrollmentRepo.save(enrollment);
    }

    @Override
    public Submission submitAssignment(Long userId, Long assignmentId, Submission submission) {
        User user = userRepo.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        Assignment assignment = assignmentRepo.findById(assignmentId)
            .orElseThrow(() -> new RuntimeException("Assignment not found"));

        submission.setUser(user);
        submission.setAssignment(assignment);

        return submissionRepo.save(submission);
    }

    @Override
    public Grade viewGrade(Long userId, Long courseId) {
        return gradeRepo.findByUserIdAndCourseId(userId, courseId);
    }
}
