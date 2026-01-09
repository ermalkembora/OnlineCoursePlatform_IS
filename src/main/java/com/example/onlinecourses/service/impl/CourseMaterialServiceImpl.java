package com.example.onlinecourses.service.impl;

import com.example.onlinecourses.model.CourseMaterial;
import com.example.onlinecourses.repository.CourseMaterialRepository;
import com.example.onlinecourses.service.CourseMaterialService;
import org.springframework.stereotype.Service;

@Service
public class CourseMaterialServiceImpl implements CourseMaterialService {

    private final CourseMaterialRepository materialRepo;

    public CourseMaterialServiceImpl(CourseMaterialRepository materialRepo) {
        this.materialRepo = materialRepo;
    }

    @Override
    public CourseMaterial upload(CourseMaterial material) {
        return materialRepo.save(material);
    }

    @Override
    public void delete(Long materialId) {
        materialRepo.deleteById(materialId);
    }
}
