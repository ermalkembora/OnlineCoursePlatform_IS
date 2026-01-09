package com.example.onlinecourses;

import com.example.onlinecourses.model.*;
import com.example.onlinecourses.repository.*;
import com.example.onlinecourses.service.impl.CourseServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    CourseRepository courseRepo;

    @Mock
    AssignmentRepository assignmentRepo;

    @Mock
    CourseMaterialRepository materialRepo;

    @Mock
    CertificateRepository certificateRepo;

    @Mock
    UserRepository userRepo;

    @InjectMocks
    CourseServiceImpl service;

    private Course course;
    private Assignment assignment;
    private CourseMaterial material;
    private Certificate certificate;
    private User user;

    @BeforeEach
    void setup() {
        course = new Course();
        course.setId(1L);
        course.setTitle("Test Course");

        assignment = new Assignment();
        assignment.setId(10L);
        assignment.setTitle("Test Assignment");

        material = new CourseMaterial();
        material.setId(20L);
        material.setTitle("Test Material");
        material.setFileUrl("http://example.com");

        certificate = new Certificate();
        certificate.setId(30L);
        certificate.setName("Cert");

        user = new User();
        user.setUserId(40L);
        user.setName("Test User");
    }

    @Test
    void createCourse() {
        when(courseRepo.save(course)).thenReturn(course);

        Course result = service.createCourse(course);

        assertNotNull(result);
        verify(courseRepo).save(course);
    }

    @Test
    void getAllCourses() {
        List<Course> courses = Arrays.asList(course);
        when(courseRepo.findAll()).thenReturn(courses);

        List<Course> result = service.getAllCourses();

        assertEquals(1, result.size());
        verify(courseRepo).findAll();
    }

    @Test
    void addAssignment() {
        when(courseRepo.findById(course.getId())).thenReturn(Optional.of(course));
        when(assignmentRepo.save(any(Assignment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Assignment result = service.addAssignment(course.getId(), assignment);

        assertNotNull(result);
        assertEquals(course, result.getCourse());
        verify(courseRepo).findById(course.getId());
        verify(assignmentRepo).save(assignment);
    }

    @Test
    void updateMaterial() {
        CourseMaterial updatedMaterial = new CourseMaterial();
        updatedMaterial.setTitle("Updated Title");
        updatedMaterial.setFileUrl("http://newurl.com");
        updatedMaterial.setContent("New Content");

        // 'material' is the existing entity returned from repo
        when(materialRepo.findById(material.getId())).thenReturn(Optional.of(material));
        when(materialRepo.save(any(CourseMaterial.class))).thenAnswer(invocation -> invocation.getArgument(0));

        CourseMaterial result = service.updateMaterial(course.getId(), material.getId(), updatedMaterial);

        assertNotNull(result);
        assertEquals("Updated Title", result.getTitle());
        assertEquals("http://newurl.com", result.getFileUrl());
        assertEquals("New Content", result.getContent());

        verify(materialRepo).findById(material.getId());
        verify(materialRepo).save(material);  // 'material' is the instance updated & saved
    }

    @Test
    void generateCertificate() {
        when(courseRepo.findById(course.getId())).thenReturn(Optional.of(course));
        when(certificateRepo.save(any(Certificate.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Certificate result = service.generateCertificate(course.getId());

        assertNotNull(result);
        assertEquals(course, result.getCourse());
        verify(courseRepo).findById(course.getId());
        verify(certificateRepo).save(any(Certificate.class));
    }

    @Test
    void addStudent() {
        when(courseRepo.findById(course.getId())).thenReturn(Optional.of(course));
        when(userRepo.findById(user.getUserId())).thenReturn(Optional.of(user));
        when(courseRepo.save(course)).thenReturn(course);

        Course result = service.addStudent(course.getId(), user.getUserId());

        assertNotNull(result);
        assertTrue(result.getStudents().contains(user));
        verify(courseRepo).findById(course.getId());
        verify(userRepo).findById(user.getUserId());
        verify(courseRepo).save(course);
    }

    @Test
    void removeStudent() {
        course.getStudents().add(user);

        when(courseRepo.findById(course.getId())).thenReturn(Optional.of(course));
        when(userRepo.findById(user.getUserId())).thenReturn(Optional.of(user));
        when(courseRepo.save(course)).thenReturn(course);

        Course result = service.removeStudent(course.getId(), user.getUserId());

        assertNotNull(result);
        assertFalse(result.getStudents().contains(user));
        verify(courseRepo).findById(course.getId());
        verify(userRepo).findById(user.getUserId());
        verify(courseRepo).save(course);
    }
}
