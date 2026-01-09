package com.example.onlinecourses;

import com.example.onlinecourses.model.Feedback;
import com.example.onlinecourses.repository.FeedbackRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.onlinecourses.service.impl.FeedbackServiceImpl;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class FeedbackServiceTest {

    @Mock
    private FeedbackRepository feedbackRepo;

    @InjectMocks
    private FeedbackServiceImpl feedbackService;

    private Feedback feedback;

    @BeforeEach
    public void setUp() {
        feedback = new Feedback();
        feedback.setId(1L);
        // Set other fields if needed
    }

    @Test
    public void addFeedback() {
        when(feedbackRepo.save(feedback)).thenReturn(feedback);

        Feedback result = feedbackService.addFeedback(feedback);

        assertNotNull(result);
        assertEquals(feedback.getId(), result.getId());
        verify(feedbackRepo).save(feedback);
    }

    @Test
    public void deleteFeedback() {
        Long feedbackId = 1L;

        doNothing().when(feedbackRepo).deleteById(feedbackId);

        feedbackService.deleteFeedback(feedbackId);

        verify(feedbackRepo).deleteById(feedbackId);
    }
}
