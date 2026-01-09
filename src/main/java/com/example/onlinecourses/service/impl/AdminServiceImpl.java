package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.*;
import com.example.onlinecourses.repository.*;
import com.example.onlinecourses.service.AdminService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepo;
    private final CourseRepository courseRepo;
    private final ReportRepository reportRepo;

    public AdminServiceImpl(UserRepository userRepo,
                            CourseRepository courseRepo,
                            ReportRepository reportRepo) {
        this.userRepo = userRepo;
        this.courseRepo = courseRepo;
        this.reportRepo = reportRepo;
    }

    @Override
    public List<User> manageUsers() {
        return userRepo.findAll();
    }

    @Override
    public List<Course> manageCourses() {
        return courseRepo.findAll();
    }

    @Override
    public List<Report> viewReports() {
        return reportRepo.findAll();
    }
}
