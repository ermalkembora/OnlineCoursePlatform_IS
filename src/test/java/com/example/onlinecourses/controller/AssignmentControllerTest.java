package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Assignment;
import com.example.onlinecourses.service.AssignmentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
    controllers = AssignmentController.class,
    excludeAutoConfiguration = org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
)
class AssignmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AssignmentService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void createAssignment() throws Exception {
        Assignment assignment = new Assignment();
        when(service.create(assignment)).thenReturn(assignment);

        mockMvc.perform(post("/assignments")
                .contentType("application/json")
                .content(mapper.writeValueAsString(assignment)))
                .andExpect(status().isOk());
    }

    @Test
    void updateAssignment() throws Exception {
        Assignment assignment = new Assignment();
        when(service.update(1L, assignment)).thenReturn(assignment);

        mockMvc.perform(put("/assignments/1")
                .contentType("application/json")
                .content(mapper.writeValueAsString(assignment)))
                .andExpect(status().isOk());
    }
}
