package com.example.onlinecourses;

import com.example.onlinecourses.model.*;
import com.example.onlinecourses.repository.*;
import com.example.onlinecourses.service.impl.AdminServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminServiceTest {  // <-- public class

    @Mock
    private UserRepository userRepo;

    @Mock
    private CourseRepository courseRepo;

    @Mock
    private ReportRepository reportRepo;

    @InjectMocks
    private AdminServiceImpl adminService;

    private User user1;
    private User user2;

    private Course course1;
    private Course course2;

    private Report report1;
    private Report report2;

    @BeforeEach
    void setup() {
        user1 = new User();
        user1.setUserId(1L);
        user1.setName("User One");

        user2 = new User();
        user2.setUserId(2L);
        user2.setName("User Two");

        course1 = new Course();
        course1.setId(10L);
        course1.setTitle("Course One");

        course2 = new Course();
        course2.setId(20L);
        course2.setTitle("Course Two");

        report1 = new Report();
        report1.setId(100L);

        report2 = new Report();
        report2.setId(200L);
    }

    @Test
    void manageUsers() {
        List<User> users = Arrays.asList(user1, user2);
        when(userRepo.findAll()).thenReturn(users);

        List<User> result = adminService.manageUsers();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.contains(user1));
        assertTrue(result.contains(user2));

        verify(userRepo, times(1)).findAll();
    }

    @Test
    void manageCourses() {
        List<Course> courses = Arrays.asList(course1, course2);
        when(courseRepo.findAll()).thenReturn(courses);

        List<Course> result = adminService.manageCourses();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.contains(course1));
        assertTrue(result.contains(course2));

        verify(courseRepo, times(1)).findAll();
    }

    @Test
    void viewReports() {
        List<Report> reports = Arrays.asList(report1, report2);
        when(reportRepo.findAll()).thenReturn(reports);

        List<Report> result = adminService.viewReports();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.contains(report1));
        assertTrue(result.contains(report2));

        verify(reportRepo, times(1)).findAll();
    }
}
