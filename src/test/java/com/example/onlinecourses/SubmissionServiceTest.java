package com.example.onlinecourses;

import com.example.onlinecourses.model.Submission;
import com.example.onlinecourses.repository.SubmissionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.onlinecourses.service.impl.SubmissionServiceImpl;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class SubmissionServiceTest {

    @Mock
    private SubmissionRepository submissionRepo;

    @InjectMocks
    private SubmissionServiceImpl submissionService;

    private Submission submission;

    @BeforeEach
    void setUp() {
        submission = new Submission();
        submission.setId(1L);
        // Set other fields if needed
    }

    @Test
    void upload_submission() {
        when(submissionRepo.save(submission)).thenReturn(submission);

        Submission result = submissionService.upload(submission);

        assertNotNull(result);
        assertEquals(submission.getId(), result.getId());
        verify(submissionRepo).save(submission);
    }
}
