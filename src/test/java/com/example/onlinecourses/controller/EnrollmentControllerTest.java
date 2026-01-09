package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Enrollment;
import com.example.onlinecourses.service.EnrollmentService;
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
    controllers = EnrollmentController.class,
    excludeAutoConfiguration = org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
)
class EnrollmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EnrollmentService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void enrollStudent() throws Exception {
        Enrollment enrollment = new Enrollment();
        when(service.enroll(enrollment)).thenReturn(enrollment);

        mockMvc.perform(post("/enrollments")
                .contentType("application/json")
                .content(mapper.writeValueAsString(enrollment)))
                .andExpect(status().isOk());
    }

    @Test
    void cancelEnrollment() throws Exception {
        mockMvc.perform(delete("/enrollments/1"))
                .andExpect(status().isOk());
    }
}
