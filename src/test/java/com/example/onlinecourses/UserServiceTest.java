package com.example.onlinecourses;

import com.example.onlinecourses.model.*;
import com.example.onlinecourses.repository.*;
import com.example.onlinecourses.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepo;

    @Mock
    private CourseRepository courseRepo;

    @Mock
    private EnrollmentRepository enrollmentRepo;

    @Mock
    private SubmissionRepository submissionRepo;

    @Mock
    private GradeRepository gradeRepo;

    @Mock
    private AssignmentRepository assignmentRepo;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private Enrollment enrollment;
    private Submission submission;
    private Grade grade;

    @BeforeEach
    void setup() {
        user = new User();
        user.setUserId(1L);
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setPassword("password");

        enrollment = new Enrollment();
        enrollment.setId(1L);
        enrollment.setUser(user);

        submission = new Submission();
        submission.setId(1L);
        submission.setUser(user);

        grade = new Grade();
        grade.setId(1L);
        grade.setValue(95.0);
        grade.setSubmission(submission);
    }

    @Test
    void login() {
        when(userRepo.findByNameAndPassword(user.getName(), user.getPassword())).thenReturn(user);

        User result = userService.login(user.getName(), user.getPassword());

        assertNotNull(result);
        assertEquals(user.getName(), result.getName());
        verify(userRepo).findByNameAndPassword(user.getName(), user.getPassword());
    }

    @Test
    void register() {
        when(userRepo.save(user)).thenReturn(user);

        User result = userService.register(user);

        assertNotNull(result);
        assertEquals(user.getEmail(), result.getEmail());
        verify(userRepo).save(user);
    }

    @Test
void requestEnrollment() {
    // Arrange
    when(userRepo.findById(user.getUserId())).thenReturn(Optional.of(user));

    Course course = new Course();
    course.setId(10L);
    when(courseRepo.findById(10L)).thenReturn(Optional.of(course));

    when(enrollmentRepo.save(any(Enrollment.class))).thenAnswer(invocation -> invocation.getArgument(0));

    // Act
    Enrollment result = userService.requestEnrollment(user.getUserId(), 10L);

    // Assert
    assertNotNull(result);
    assertEquals(user, result.getUser());
    assertEquals(course, result.getCourse());  // This should not be null now
    verify(userRepo).findById(user.getUserId());
    verify(courseRepo).findById(10L);
    verify(enrollmentRepo).save(any(Enrollment.class));
}

@Test
void submitAssignment() {
    // Arrange
    when(userRepo.findById(user.getUserId())).thenReturn(Optional.of(user));

    Assignment assignment = new Assignment();
    assignment.setId(20L);
    when(assignmentRepo.findById(20L)).thenReturn(Optional.of(assignment));

    when(submissionRepo.save(any(Submission.class))).thenAnswer(invocation -> invocation.getArgument(0));

    Submission subToSubmit = new Submission();

    // Act
    Submission result = userService.submitAssignment(user.getUserId(), 20L, subToSubmit);

    // Assert
    assertNotNull(result);
    assertEquals(user, result.getUser());
    assertEquals(assignment, result.getAssignment());
    verify(userRepo).findById(user.getUserId());
    verify(assignmentRepo).findById(20L);
    verify(submissionRepo).save(any(Submission.class));
}


    @Test
    void viewGrade() {
        when(gradeRepo.findByUserIdAndCourseId(user.getUserId(), 10L))
            .thenReturn(grade);

        Grade result = userService.viewGrade(user.getUserId(), 10L);

        assertNotNull(result);
        assertEquals(95.0, result.getValue());
        verify(gradeRepo).findByUserIdAndCourseId(user.getUserId(), 10L);
    }
}
