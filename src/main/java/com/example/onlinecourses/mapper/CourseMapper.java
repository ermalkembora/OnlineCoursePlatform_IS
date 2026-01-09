package com.example.onlinecourses.mapper;

import com.example.onlinecourses.dto.response.CourseResponseDTO;
import com.example.onlinecourses.model.Course;

public class CourseMapper {

    public static CourseResponseDTO toDto(Course course) {

        CourseResponseDTO dto = new CourseResponseDTO();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setDescription(course.getDescription());
        dto.setPrice(course.getPrice());

        if (course.getInstructor() != null) {
            dto.setInstructorName(course.getInstructor().getName());
        }

        if (course.getCategory() != null) {
            dto.setCategoryName(course.getCategory().getName());
        }

        return dto;
    }
}
