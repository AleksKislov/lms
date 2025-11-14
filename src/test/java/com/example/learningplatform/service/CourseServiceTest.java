package com.example.learningplatform.service;

import com.example.learningplatform.entity.Category;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.entity.enums.UserRole;
import com.example.learningplatform.repository.CategoryRepository;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@Transactional
class CourseServiceTest {

    @Autowired
    private CourseService courseService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void testCreateCourse() {
        // Arrange
        User teacher = new User("Dr. Smith", "smith@example.com", UserRole.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category("Programming");
        category = categoryRepository.save(category);

        Course course = Course.builder()
                .title("Java Basics")
                .description("Learn Java")
                .duration(30)
                .startDate(LocalDate.now())
                .build();

        // Act
        Course createdCourse = courseService.createCourse(course, teacher.getId(), category.getId());

        // Assert
        assertThat(createdCourse.getId()).isNotNull();
        assertThat(createdCourse.getTitle()).isEqualTo("Java Basics");
        assertThat(createdCourse.getTeacher().getName()).isEqualTo("Dr. Smith");
        assertThat(createdCourse.getCategory().getName()).isEqualTo("Programming");
    }

    @Test
    void testGetCourseById() {
        // Arrange
        User teacher = new User("Dr. Johnson", "johnson@example.com", UserRole.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category("Data Science");
        category = categoryRepository.save(category);

        Course course = Course.builder()
                .title("Python Basics")
                .description("Learn Python")
                .teacher(teacher)
                .category(category)
                .build();
        course = courseRepository.save(course);

        // Act
        Course foundCourse = courseService.getCourseById(course.getId());

        // Assert
        assertThat(foundCourse).isNotNull();
        assertThat(foundCourse.getTitle()).isEqualTo("Python Basics");
    }

    @Test
    void testGetCourseByIdNotFound() {
        // Act & Assert
        assertThatThrownBy(() -> courseService.getCourseById(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Course not found");
    }

    @Test
    void testGetAllCourses() {
        // Arrange
        User teacher = new User("Dr. Lee", "lee@example.com", UserRole.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category("Design");
        category = categoryRepository.save(category);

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
        List<Course> courses = courseService.getAllCourses();

        // Assert
        assertThat(courses).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    void testGetCoursesByTeacher() {
        // Arrange
        User teacher = new User("Dr. Brown", "brown@example.com", UserRole.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category("Business");
        category = categoryRepository.save(category);

        Course course1 = Course.builder()
                .title("Course A")
                .description("Description A")
                .teacher(teacher)
                .category(category)
                .build();

        Course course2 = Course.builder()
                .title("Course B")
                .description("Description B")
                .teacher(teacher)
                .category(category)
                .build();

        courseRepository.saveAll(List.of(course1, course2));

        // Act
        List<Course> courses = courseService.getCoursesByTeacher(teacher.getId());

        // Assert
        assertThat(courses).hasSize(2);
        User finalTeacher = teacher;
        assertThat(courses).extracting(Course::getTeacher)
                .allMatch(t -> t.getId().equals(finalTeacher.getId()));
    }

    @Test
    void testUpdateCourse() {
        // Arrange
        User teacher = new User("Dr. White", "white@example.com", UserRole.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category("Mathematics");
        category = categoryRepository.save(category);

        Course course = Course.builder()
                .title("Old Title")
                .description("Old Description")
                .duration(30)
                .teacher(teacher)
                .category(category)
                .build();
        course = courseRepository.save(course);

        Course updatedDetails = Course.builder()
                .title("New Title")
                .description("New Description")
                .duration(60)
                .build();

        // Act
        Course updatedCourse = courseService.updateCourse(course.getId(), updatedDetails);

        // Assert
        assertThat(updatedCourse.getTitle()).isEqualTo("New Title");
        assertThat(updatedCourse.getDescription()).isEqualTo("New Description");
        assertThat(updatedCourse.getDuration()).isEqualTo(60);
    }

    @Test
    void testDeleteCourse() {
        // Arrange
        User teacher = new User("Dr. Green", "green@example.com", UserRole.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category("Science");
        category = categoryRepository.save(category);

        Course course = Course.builder()
                .title("To Delete")
                .description("This will be deleted")
                .teacher(teacher)
                .category(category)
                .build();
        course = courseRepository.save(course);
        Long courseId = course.getId();

        // Act
        courseService.deleteCourse(courseId);

        // Assert
        assertThatThrownBy(() -> courseService.getCourseById(courseId))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Course not found");
    }
}