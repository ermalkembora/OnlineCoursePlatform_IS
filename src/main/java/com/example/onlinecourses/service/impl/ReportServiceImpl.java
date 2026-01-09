package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.Report;
import com.example.onlinecourses.repository.ReportRepository;
import com.example.onlinecourses.service.ReportService;
import org.springframework.stereotype.Service;

@Service
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepo;

    public ReportServiceImpl(ReportRepository reportRepo) {
        this.reportRepo = reportRepo;
    }

    @Override
    public Report generateReport() {
        return reportRepo.generateReport(); // Calls the custom method in ReportRepository
    }
}
