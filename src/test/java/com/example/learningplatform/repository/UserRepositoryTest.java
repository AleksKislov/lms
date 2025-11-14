package com.example.learningplatform.repository;

import com.example.learningplatform.entity.User;
import com.example.learningplatform.entity.enums.UserRole;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testCreateAndFindUser() {
        // Arrange
        User user = new User("John Doe", "john@example.com", UserRole.STUDENT);
        // Act
        User savedUser = userRepository.save(user);
        Optional<User> foundUser = userRepository.findById(savedUser.getId());

        // Assert
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getName()).isEqualTo("John Doe");
        assertThat(foundUser.get().getEmail()).isEqualTo("john@example.com");
        assertThat(foundUser.get().getRole()).isEqualTo(UserRole.STUDENT);
    }

    @Test
    void testFindByEmail() {
        // Arrange
        User user = new User("Jane Smith", "jane@example.com", UserRole.TEACHER);
        userRepository.save(user);

        // Act
        Optional<User> foundUser = userRepository.findByEmail("jane@example.com");

        // Assert
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getName()).isEqualTo("Jane Smith");
    }

    @Test
    void testFindByRole() {
        // Arrange
        User student1 = new User("Student 1", "student1@example.com", UserRole.STUDENT);
        User student2 = new User("Student 2", "student2@example.com", UserRole.STUDENT);
        User teacher = new User("Teacher 1", "teacher1@example.com", UserRole.TEACHER);

        userRepository.saveAll(List.of(student1, student2, teacher));

        // Act
        List<User> students = userRepository.findByRole(UserRole.STUDENT);

        // Assert
        assertThat(students).hasSize(2);
        assertThat(students).extracting(User::getRole)
                .containsOnly(UserRole.STUDENT);
    }

    @Test
    void testUpdateUser() {
        // Arrange
        User user = new User("Old Name", "old@example.com", UserRole.STUDENT);
        User savedUser = userRepository.save(user);

        // Act
        savedUser.setName("New Name");
        savedUser.setEmail("new@example.com");
        User updatedUser = userRepository.save(savedUser);

        // Assert
        assertThat(updatedUser.getName()).isEqualTo("New Name");
        assertThat(updatedUser.getEmail()).isEqualTo("new@example.com");
    }

    @Test
    void testDeleteUser() {
        // Arrange
        User user = new User("To Delete", "delete@example.com", UserRole.STUDENT);
        User savedUser = userRepository.save(user);
        Long userId = savedUser.getId();

        // Act
        userRepository.deleteById(userId);
        Optional<User> deletedUser = userRepository.findById(userId);

        // Assert
        assertThat(deletedUser).isEmpty();
    }
}