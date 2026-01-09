package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.Course;
import com.example.onlinecourses.service.CourseService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
    controllers = CourseController.class,
    excludeAutoConfiguration = org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
)
class CourseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CourseService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void createCourse() throws Exception {
        Course course = new Course();
        when(service.createCourse(course)).thenReturn(course);

        mockMvc.perform(post("/courses")
                .contentType("application/json")
                .content(mapper.writeValueAsString(course)))
                .andExpect(status().isOk());
    }

    @Test
    void getAllCourses() throws Exception {
        when(service.getAllCourses()).thenReturn(java.util.List.of());
        mockMvc.perform(get("/courses")).andExpect(status().isOk());
    }
}
