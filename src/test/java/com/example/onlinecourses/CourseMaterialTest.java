package com.example.onlinecourses;

import com.example.onlinecourses.model.CourseMaterial;
import com.example.onlinecourses.repository.CourseMaterialRepository;
import com.example.onlinecourses.service.impl.CourseMaterialServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class CourseMaterialTest {

    @Mock
    private CourseMaterialRepository materialRepo;

    @InjectMocks
    private CourseMaterialServiceImpl materialService;

    private CourseMaterial material;

    @BeforeEach
    public void setUp() {
        material = new CourseMaterial();
        material.setTitle("Test Material");
        material.setFileUrl("http://example.com/file.pdf");
    }

    @Test
    public void upload_material() {
        when(materialRepo.save(material)).thenReturn(material);

        CourseMaterial result = materialService.upload(material);

        assertNotNull(result);
        assertEquals("Test Material", result.getTitle());
        assertEquals("http://example.com/file.pdf", result.getFileUrl());
        verify(materialRepo).save(material);
    }

    @Test
    public void delete_material() {
        Long materialId = 1L;

        doNothing().when(materialRepo).deleteById(materialId);

        materialService.delete(materialId);

        verify(materialRepo).deleteById(materialId);
    }
}
