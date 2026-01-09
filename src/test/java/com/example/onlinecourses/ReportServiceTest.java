package com.example.onlinecourses;

import com.example.onlinecourses.model.Report;
import com.example.onlinecourses.repository.ReportRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.onlinecourses.service.impl.ReportServiceImpl;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ReportServiceTest {

    @Mock
    private ReportRepository reportRepo;

    @InjectMocks
    private ReportServiceImpl reportService;

    private Report report;

    @BeforeEach
    void setUp() {
        report = new Report();
        report.setId(1L);
        // Set other fields if needed
    }

    @Test
    void generateReport() {
        when(reportRepo.generateReport()).thenReturn(report);

        Report result = reportService.generateReport();

        assertNotNull(result);
        assertEquals(report.getId(), result.getId());
        verify(reportRepo).generateReport();
    }
}
