package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Report;
import com.example.onlinecourses.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping("/generate")
    public Report generateReport() {
        return service.generateReport();
    }
}
