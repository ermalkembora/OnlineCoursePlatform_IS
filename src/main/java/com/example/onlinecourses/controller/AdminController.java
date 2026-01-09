package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.User;
import com.example.onlinecourses.model.Course;
import com.example.onlinecourses.model.Report;
import com.example.onlinecourses.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    @GetMapping("/users")
    public List<User> manageUsers() {
        return service.manageUsers();
    }

    @GetMapping("/courses")
    public List<Course> manageCourses() {
        return service.manageCourses();
    }

    @GetMapping("/reports")
    public List<Report> viewReports() {
        return service.viewReports();
    }
}
