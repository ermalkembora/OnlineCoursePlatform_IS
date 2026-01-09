package com.example.onlinecourses;

import com.example.onlinecourses.model.Assignment;
import com.example.onlinecourses.repository.AssignmentRepository;
import com.example.onlinecourses.service.impl.AssignmentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class AssignmentServiceTest {

    @Mock
    private AssignmentRepository assignmentRepo;

    @InjectMocks
    private AssignmentServiceImpl assignmentService;

    private Assignment assignment;

    @BeforeEach
    void setUp() {
        assignment = new Assignment();
        assignment.setTitle("Test Assignment");
    }

    @Test
    void create() {
        when(assignmentRepo.save(assignment)).thenReturn(assignment);

        Assignment result = assignmentService.create(assignment);

        assertNotNull(result);
        assertEquals("Test Assignment", result.getTitle());
        verify(assignmentRepo).save(assignment);
    }

    @Test
    void update() {
        Long id = 1L;
        Assignment updatedAssignment = new Assignment();
        updatedAssignment.setTitle("Updated Title");

        when(assignmentRepo.save(any(Assignment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Assignment result = assignmentService.update(id, updatedAssignment);

        assertNotNull(result);
        assertEquals(id, result.getId());
        assertEquals("Updated Title", result.getTitle());
        verify(assignmentRepo).save(updatedAssignment);
    }
}
