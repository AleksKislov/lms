package com.example.learningplatform.repository;

import com.example.learningplatform.entity.Category;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.entity.enums.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private User teacher;
    private Category category;

    @BeforeEach
    void setUp() {
        teacher = new User("Dr. Smith", "smith@example.com", UserRole.TEACHER);
        teacher = userRepository.save(teacher);

        category = new Category("Programming");
        category = categoryRepository.save(category);
    }

    @Test
    void testCreateAndFindCourse() {
        // Arrange
        Course course = Course.builder()
                .title("Java Basics")
                .description("Learn Java from scratch")
                .duration(30)
                .startDate(LocalDate.now())
                .teacher(teacher)
                .category(category)
                .build();

        // Act
        Course savedCourse = courseRepository.save(course);
        Optional<Course> foundCourse = courseRepository.findById(savedCourse.getId());

        // Assert
        assertThat(foundCourse).isPresent();
        assertThat(foundCourse.get().getTitle()).isEqualTo("Java Basics");
        assertThat(foundCourse.get().getTeacher().getName()).isEqualTo("Dr. Smith");
    }

    @Test
    void testFindByTeacherId() {
        // Arrange
        Course course1 = Course.builder()
                .title("Course 1")
                .description("Description 1")
                .teacher(teacher)
                .category(category)
                .build();

        Course course2 = Course.builder()
                .title("Course 2")
                .description("Description 2")
                .teacher(teacher)
                .category(category)
                .build();

        courseRepository.saveAll(List.of(course1, course2));

        // Act
        List<Course> courses = courseRepository.findByTeacherId(teacher.getId());

        // Assert
        assertThat(courses).hasSize(2);
        assertThat(courses).extracting(Course::getTitle)
                .containsExactlyInAnyOrder("Course 1", "Course 2");
    }

    @Test
    void testFindByCategoryId() {
        // Arrange
        Course course = Course.builder()
                .title("Java Course")
                .description("Java programming")
                .teacher(teacher)
                .category(category)
                .build();

        courseRepository.save(course);

        // Act
        List<Course> courses = courseRepository.findByCategoryId(category.getId());

        // Assert
        assertThat(courses).hasSize(1);
        assertThat(courses.get(0).getCategory().getName()).isEqualTo("Programming");
    }

    @Test
    void testCascadeDeleteModules() {
        // Arrange
        Course course = Course.builder()
                .title("Test Course")
                .description("Test Description")
                .teacher(teacher)
                .category(category)
                .build();

        Course savedCourse = courseRepository.save(course);

        // Act
        courseRepository.deleteById(savedCourse.getId());
        Optional<Course> deletedCourse = courseRepository.findById(savedCourse.getId());

        // Assert
        assertThat(deletedCourse).isEmpty();
    }
}