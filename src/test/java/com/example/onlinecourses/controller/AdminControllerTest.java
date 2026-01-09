package com.example.onlinecourses.controller;

import com.example.onlinecourses.service.AdminService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
    controllers = AdminController.class,
    excludeAutoConfiguration = org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
)
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AdminService service;

    @Test
    void shouldGetUsers() throws Exception {
        when(service.manageUsers()).thenReturn(List.of());
        mockMvc.perform(get("/admin/users")).andExpect(status().isOk());
    }

    @Test
    void shouldGetCourses() throws Exception {
        when(service.manageCourses()).thenReturn(List.of());
        mockMvc.perform(get("/admin/courses")).andExpect(status().isOk());
    }

    @Test
    void shouldGetReports() throws Exception {
        when(service.viewReports()).thenReturn(List.of());
        mockMvc.perform(get("/admin/reports")).andExpect(status().isOk());
    }
}
