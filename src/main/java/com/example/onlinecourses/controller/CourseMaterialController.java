package com.example.onlinecourses.controller;

import com.example.onlinecourses.model.CourseMaterial;
import com.example.onlinecourses.service.CourseMaterialService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/materials")
public class CourseMaterialController {

    private final CourseMaterialService service;

    public CourseMaterialController(CourseMaterialService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public CourseMaterial upload(@RequestBody CourseMaterial material) {
        return service.upload(material);
    }

    @DeleteMapping("/{materialId}")
    public void delete(@PathVariable Long materialId) {
        service.delete(materialId);
    }
}
