package com.example.learningplatform;

import com.example.learningplatform.entity.*;
import com.example.learningplatform.entity.Module;
import com.example.learningplatform.entity.enums.QuestionType;
import com.example.learningplatform.entity.enums.UserRole;
import com.example.learningplatform.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final CategoryRepository categoryRepository;
    private final CourseRepository courseRepository;
    private final ModuleRepository moduleRepository;
    private final LessonRepository lessonRepository;
    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final AnswerOptionRepository answerOptionRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final TagRepository tagRepository;
    private final CourseReviewRepository reviewRepository;

    @Override
    @Transactional
    public void run(String... args) {
        log.info("Starting data initialization...");

        // Create Users
        User teacher1 = User.builder()
                .name("Dr. Sarah Johnson")
                .email("sarah.johnson@university.edu")
                .role(UserRole.TEACHER)
                .password("password123")
                .build();
        teacher1 = userRepository.save(teacher1);

        User teacher2 = User.builder()
                .name("Prof. Michael Chen")
                .email("michael.chen@university.edu")
                .role(UserRole.TEACHER)
                .password("password123")
                .build();
        teacher2 = userRepository.save(teacher2);

        User student1 = User.builder()
                .name("John Doe")
                .email("john.doe@student.edu")
                .role(UserRole.STUDENT)
                .password("password123")
                .build();
        student1 = userRepository.save(student1);

        User student2 = User.builder()
                .name("Jane Smith")
                .email("jane.smith@student.edu")
                .role(UserRole.STUDENT)
                .password("password123")
                .build();
        student2 = userRepository.save(student2);

        User admin = User.builder()
                .name("Admin User")
                .email("admin@university.edu")
                .role(UserRole.ADMIN)
                .password("admin123")
                .build();
        admin = userRepository.save(admin);

        log.info("Created {} users", 5);

        // Create Profiles
        Profile profile1 = Profile.builder()
                .user(teacher1)
                .bio("Experienced professor with 15 years in software engineering")
                .avatarUrl("https://example.com/avatars/sarah.jpg")
                .phone("+1-555-0101")
                .build();
        profileRepository.save(profile1);

        Profile profile2 = Profile.builder()
                .user(student1)
                .bio("Computer Science major, passionate about web development")
                .avatarUrl("https://example.com/avatars/john.jpg")
                .phone("+1-555-0102")
                .build();
        profileRepository.save(profile2);

        log.info("Created profiles");

        // Create Categories
        Category programmingCategory = Category.builder()
                .name("Programming")
                .description("Software development and programming languages")
                .build();
        programmingCategory = categoryRepository.save(programmingCategory);

        Category dataCategory = Category.builder()
                .name("Data Science")
                .description("Data analysis, machine learning, and statistics")
                .build();
        dataCategory = categoryRepository.save(dataCategory);

        Category designCategory = Category.builder()
                .name("Design")
                .description("UI/UX design and graphic design")
                .build();
        designCategory = categoryRepository.save(designCategory);

        log.info("Created {} categories", 3);

        // Create Tags
        Tag javaTag = tagRepository.save(new Tag("Java"));
        Tag springTag = tagRepository.save(new Tag("Spring Boot"));
        Tag beginnerTag = tagRepository.save(new Tag("Beginner"));
        Tag advancedTag = tagRepository.save(new Tag("Advanced"));

        // Create Courses
        Course javaCourse = Course.builder()
                .title("Introduction to Java Programming")
                .description("Learn Java from scratch with hands-on projects")
                .duration(60)
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusDays(60))
                .category(programmingCategory)
                .teacher(teacher1)
                .build();
        javaCourse = courseRepository.save(javaCourse);
        javaCourse.getTags().addAll(Arrays.asList(javaTag, beginnerTag));
        javaCourse = courseRepository.save(javaCourse);

        Course springCourse = Course.builder()
                .title("Advanced Spring Boot Development")
                .description("Master Spring Boot for enterprise applications")
                .duration(90)
                .startDate(LocalDate.now().plusDays(7))
                .endDate(LocalDate.now().plusDays(97))
                .category(programmingCategory)
                .teacher(teacher1)
                .build();
        springCourse = courseRepository.save(springCourse);
        springCourse.getTags().addAll(Arrays.asList(javaTag, springTag, advancedTag));
        springCourse = courseRepository.save(springCourse);

        Course dataScienceCourse = Course.builder()
                .title("Data Science Fundamentals")
                .description("Introduction to data analysis and machine learning")
                .duration(75)
                .startDate(LocalDate.now())
                .category(dataCategory)
                .teacher(teacher2)
                .build();
        dataScienceCourse = courseRepository.save(dataScienceCourse);

        log.info("Created {} courses", 3);

        // Create Modules for Java Course
        Module module1 = Module.builder()
                .course(javaCourse)
                .title("Java Basics")
                .description("Introduction to Java syntax and concepts")
                .orderIndex(1)
                .build();
        module1 = moduleRepository.save(module1);

        Module module2 = Module.builder()
                .course(javaCourse)
                .title("Object-Oriented Programming")
                .description("Learn OOP principles in Java")
                .orderIndex(2)
                .build();
        module2 = moduleRepository.save(module2);

        Module module3 = Module.builder()
                .course(javaCourse)
                .title("Collections and Generics")
                .description("Working with Java collections framework")
                .orderIndex(3)
                .build();
        module3 = moduleRepository.save(module3);

        log.info("Created {} modules", 3);

        // Create Lessons for Module 1
        Lesson lesson1 = Lesson.builder()
                .module(module1)
                .title("Variables and Data Types")
                .content("Learn about primitive and reference types in Java...")
                .videoUrl("https://example.com/videos/java-variables.mp4")
                .duration(30)
                .orderIndex(1)
                .build();
        lesson1 = lessonRepository.save(lesson1);

        Lesson lesson2 = Lesson.builder()
                .module(module1)
                .title("Control Flow Statements")
                .content("Understanding if-else, switch, and loops...")
                .videoUrl("https://example.com/videos/java-control-flow.mp4")
                .duration(45)
                .orderIndex(2)
                .build();
        lesson2 = lessonRepository.save(lesson2);

        Lesson lesson3 = Lesson.builder()
                .module(module1)
                .title("Methods and Functions")
                .content("Creating and using methods in Java...")
                .videoUrl("https://example.com/videos/java-methods.mp4")
                .duration(40)
                .orderIndex(3)
                .build();
        lesson3 = lessonRepository.save(lesson3);

        log.info("Created {} lessons", 3);

        // Create Assignments
        Assignment assignment1 = Assignment.builder()
                .lesson(lesson1)
                .title("Variables Practice")
                .description("Create a program that demonstrates all primitive data types")
                .dueDate(LocalDateTime.now().plusDays(7))
                .maxScore(100)
                .build();
        assignment1 = assignmentRepository.save(assignment1);

        Assignment assignment2 = Assignment.builder()
                .lesson(lesson2)
                .title("Control Flow Exercise")
                .description("Write a program using loops and conditional statements")
                .dueDate(LocalDateTime.now().plusDays(14))
                .maxScore(100)
                .build();
        assignment2 = assignmentRepository.save(assignment2);

        log.info("Created {} assignments", 2);

        // Create Quiz for Module 1
        Quiz quiz1 = Quiz.builder()
                .module(module1)
                .title("Java Basics Quiz")
                .description("Test your understanding of Java fundamentals")
                .timeLimit(30)
                .passingScore(7)
                .build();
        quiz1 = quizRepository.save(quiz1);

        // Create Questions
        Question question1 = Question.builder()
                .quiz(quiz1)
                .text("What is the default value of an int variable in Java?")
                .type(QuestionType.SINGLE_CHOICE)
                .points(1)
                .build();
        question1 = questionRepository.save(question1);

        // Create Answer Options
        AnswerOption option1 = AnswerOption.builder()
                .question(question1)
                .text("0")
                .isCorrect(true)
                .explanation("The default value of int is 0")
                .build();
        answerOptionRepository.save(option1);

        AnswerOption option2 = AnswerOption.builder()
                .question(question1)
                .text("null")
                .isCorrect(false)
                .explanation("null is for reference types, not primitives")
                .build();
        answerOptionRepository.save(option2);

        AnswerOption option3 = AnswerOption.builder()
                .question(question1)
                .text("1")
                .isCorrect(false)
                .build();
        answerOptionRepository.save(option3);

        Question question2 = Question.builder()
                .quiz(quiz1)
                .text("Which keyword is used to create a class in Java?")
                .type(QuestionType.SINGLE_CHOICE)
                .points(1)
                .build();
        question2 = questionRepository.save(question2);

        answerOptionRepository.save(AnswerOption.builder()
                .question(question2)
                .text("class")
                .isCorrect(true)
                .build());

        answerOptionRepository.save(AnswerOption.builder()
                .question(question2)
                .text("Class")
                .isCorrect(false)
                .build());

        answerOptionRepository.save(AnswerOption.builder()
                .question(question2)
                .text("new")
                .isCorrect(false)
                .build());

        log.info("Created quiz with {} questions", 2);

        // Create Enrollments
        Enrollment enrollment1 = Enrollment.builder()
                .student(student1)
                .course(javaCourse)
                .enrollDate(LocalDateTime.now())
                .build();
        enrollment1 = enrollmentRepository.save(enrollment1);

        Enrollment enrollment2 = Enrollment.builder()
                .student(student2)
                .course(javaCourse)
                .enrollDate(LocalDateTime.now())
                .build();
        enrollment2 = enrollmentRepository.save(enrollment2);

        Enrollment enrollment3 = Enrollment.builder()
                .student(student1)
                .course(dataScienceCourse)
                .enrollDate(LocalDateTime.now())
                .build();
        enrollment3 = enrollmentRepository.save(enrollment3);

        log.info("Created {} enrollments", 3);

        // Create Submissions
        Submission submission1 = Submission.builder()
                .assignment(assignment1)
                .student(student1)
                .content("public class Main { public static void main(String[] args) { int x = 10; ... } }")
                .submittedAt(LocalDateTime.now())
                .score(95)
                .feedback("Excellent work! All data types properly demonstrated.")
                .build();
        submissionRepository.save(submission1);

        Submission submission2 = Submission.builder()
                .assignment(assignment1)
                .student(student2)
                .content("public class DataTypesDemo { ... }")
                .submittedAt(LocalDateTime.now())
                .score(88)
                .feedback("Good job! Minor improvements needed in comments.")
                .build();
        submissionRepository.save(submission2);

        log.info("Created {} submissions", 2);

        // Create Course Reviews
        CourseReview review1 = CourseReview.builder()
                .course(javaCourse)
                .student(student1)
                .rating(5)
                .comment("Excellent course! Very well structured and easy to follow.")
                .createdAt(LocalDateTime.now())
                .build();
        reviewRepository.save(review1);

        CourseReview review2 = CourseReview.builder()
                .course(javaCourse)
                .student(student2)
                .rating(4)
                .comment("Great content, would like more practice exercises.")
                .createdAt(LocalDateTime.now())
                .build();
        reviewRepository.save(review2);

        log.info("Created {} reviews", 2);

        log.info("Data initialization completed successfully!");
        log.info("Total entities created:");
        log.info("  - Users: 5");
        log.info("  - Profiles: 2");
        log.info("  - Categories: 3");
        log.info("  - Tags: 4");
        log.info("  - Courses: 3");
        log.info("  - Modules: 3");
        log.info("  - Lessons: 3");
        log.info("  - Assignments: 2");
        log.info("  - Quizzes: 1");
        log.info("  - Questions: 2");
        log.info("  - Answer Options: 6");
        log.info("  - Enrollments: 3");
        log.info("  - Submissions: 2");
        log.info("  - Reviews: 2");
    }
}