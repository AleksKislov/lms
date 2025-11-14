package com.example.learningplatform.repository;

import com.example.learningplatform.entity.*;
import com.example.learningplatform.entity.enums.EnrollmentStatus;
import com.example.learningplatform.entity.enums.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class EnrollmentRepositoryTest {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private User student;
    private Course course;

    @BeforeEach
    void setUp() {
        student = new User("John Student", "student@example.com", UserRole.STUDENT);
        student = userRepository.save(student);

        User teacher = new User("Dr. Teacher", "teacher@example.com", UserRole.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category("Programming");
        category = categoryRepository.save(category);

        course = Course.builder()
                .title("Java Course")
                .description("Learn Java")
                .teacher(teacher)
                .category(category)
                .build();
        course = courseRepository.save(course);
    }

    @Test
    void testCreateEnrollment() {
        // Arrange
        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrollDate(LocalDateTime.now())
                .status(EnrollmentStatus.ACTIVE)
                .progress(0.0)
                .build();

        // Act
        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        // Assert
        assertThat(savedEnrollment.getId()).isNotNull();
        assertThat(savedEnrollment.getStudent().getName()).isEqualTo("John Student");
        assertThat(savedEnrollment.getCourse().getTitle()).isEqualTo("Java Course");
        assertThat(savedEnrollment.getStatus()).isEqualTo(EnrollmentStatus.ACTIVE);
    }

    @Test
    void testFindByStudentId() {
        // Arrange
        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrollDate(LocalDateTime.now())
                .status(EnrollmentStatus.ACTIVE)
                .build();
        enrollmentRepository.save(enrollment);

        // Act
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(student.getId());

        // Assert
        assertThat(enrollments).hasSize(1);
        assertThat(enrollments.get(0).getStudent().getId()).isEqualTo(student.getId());
    }

    @Test
    void testFindByCourseId() {
        // Arrange
        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrollDate(LocalDateTime.now())
                .status(EnrollmentStatus.ACTIVE)
                .build();
        enrollmentRepository.save(enrollment);

        // Act
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(course.getId());

        // Assert
        assertThat(enrollments).hasSize(1);
        assertThat(enrollments.get(0).getCourse().getId()).isEqualTo(course.getId());
    }

    @Test
    void testFindByStudentIdAndCourseId() {
        // Arrange
        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrollDate(LocalDateTime.now())
                .status(EnrollmentStatus.ACTIVE)
                .build();
        enrollmentRepository.save(enrollment);

        // Act
        Optional<Enrollment> foundEnrollment = enrollmentRepository
                .findByStudentIdAndCourseId(student.getId(), course.getId());

        // Assert
        assertThat(foundEnrollment).isPresent();
        assertThat(foundEnrollment.get().getStudent().getId()).isEqualTo(student.getId());
        assertThat(foundEnrollment.get().getCourse().getId()).isEqualTo(course.getId());
    }

    @Test
    void testUpdateEnrollmentStatus() {
        // Arrange
        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrollDate(LocalDateTime.now())
                .status(EnrollmentStatus.ACTIVE)
                .progress(50.0)
                .build();
        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        // Act
        savedEnrollment.setStatus(EnrollmentStatus.COMPLETED);
        savedEnrollment.setProgress(100.0);
        savedEnrollment.setCompletionDate(LocalDateTime.now());
        Enrollment updatedEnrollment = enrollmentRepository.save(savedEnrollment);

        // Assert
        assertThat(updatedEnrollment.getStatus()).isEqualTo(EnrollmentStatus.COMPLETED);
        assertThat(updatedEnrollment.getProgress()).isEqualTo(100.0);
        assertThat(updatedEnrollment.getCompletionDate()).isNotNull();
    }
}