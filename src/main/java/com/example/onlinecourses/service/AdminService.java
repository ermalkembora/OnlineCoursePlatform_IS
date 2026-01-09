package com.example.onlinecourses.service;

import com.example.onlinecourses.model.*;

import java.util.List;

public interface AdminService {
    List<User> manageUsers();
    List<Course> manageCourses();
    List<Report> viewReports();
}
