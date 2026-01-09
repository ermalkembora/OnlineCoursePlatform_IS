package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Feedback;
import com.example.onlinecourses.service.FeedbackService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
    controllers = FeedbackController.class,
    excludeAutoConfiguration = org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
)
class FeedbackControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FeedbackService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void addFeedback() throws Exception {
        Feedback feedback = new Feedback();
        when(service.addFeedback(feedback)).thenReturn(feedback);

        mockMvc.perform(post("/feedbacks")
                .contentType("application/json")
                .content(mapper.writeValueAsString(feedback)))
                .andExpect(status().isOk());
    }

    @Test
    void deleteFeedback() throws Exception {
        mockMvc.perform(delete("/feedbacks/1"))
                .andExpect(status().isOk());
    }
}
