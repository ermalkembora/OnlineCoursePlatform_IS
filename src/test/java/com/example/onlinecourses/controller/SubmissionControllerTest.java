package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Submission;
import com.example.onlinecourses.service.SubmissionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
    controllers = SubmissionController.class,
    excludeAutoConfiguration = org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
)
class SubmissionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SubmissionService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void uploadSubmission() throws Exception {
        Submission submission = new Submission();
        when(service.upload(submission)).thenReturn(submission);

        mockMvc.perform(post("/submissions/upload")
                .contentType("application/json")
                .content(mapper.writeValueAsString(submission)))
                .andExpect(status().isOk());
    }
}
