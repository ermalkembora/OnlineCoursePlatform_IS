package com.example.onlinecourses.service;

import com.example.onlinecourses.model.CourseMaterial;

public interface CourseMaterialService {
    CourseMaterial upload(CourseMaterial material);
    void delete(Long materialId);
}
