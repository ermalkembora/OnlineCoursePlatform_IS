package com.example.onlinecourses;

import com.example.onlinecourses.model.Enrollment;
import com.example.onlinecourses.repository.EnrollmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import com.example.onlinecourses.service.impl.EnrollmentServiceImpl;

@ExtendWith(MockitoExtension.class)
public class EnrollmentServiceTest {

    @Mock
    private EnrollmentRepository enrollmentRepo;

    @InjectMocks
    private EnrollmentServiceImpl enrollmentService;

    private Enrollment enrollment;

    @BeforeEach
    public void setUp() {
        enrollment = new Enrollment();
        enrollment.setId(1L);
        // Set other fields if needed, e.g. user, course, status
    }

    @Test
    public void enroll() {
        when(enrollmentRepo.save(enrollment)).thenReturn(enrollment);

        Enrollment result = enrollmentService.enroll(enrollment);

        assertNotNull(result);
        assertEquals(enrollment.getId(), result.getId());
        verify(enrollmentRepo).save(enrollment);
    }

    @Test
    public void updateStatus() {
        Long newId = 2L;
        Enrollment updatedEnrollment = new Enrollment();
        // Optionally set other fields

        when(enrollmentRepo.save(any(Enrollment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Enrollment result = enrollmentService.updateStatus(newId, updatedEnrollment);

        assertNotNull(result);
        assertEquals(newId, result.getId());
        verify(enrollmentRepo).save(updatedEnrollment);
    }

    @Test
    public void cancelEnrollment() {
        Long idToDelete = 3L;

        doNothing().when(enrollmentRepo).deleteById(idToDelete);

        enrollmentService.cancelEnrollment(idToDelete);

        verify(enrollmentRepo).deleteById(idToDelete);
    }
}
