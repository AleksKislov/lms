package com.example.learningplatform.service;

import com.example.learningplatform.entity.*;
import com.example.learningplatform.entity.Module;
import com.example.learningplatform.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;
    private final ModuleRepository moduleRepository;
    private final QuizSubmissionRepository quizSubmissionRepository;
    private final UserRepository userRepository;

    @Transactional
    public Quiz createQuiz(Quiz quiz, Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new RuntimeException("Module not found"));

        quiz.setModule(module);
        return quizRepository.save(quiz);
    }

    @Transactional(readOnly = true)
    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
    }

    @Transactional(readOnly = true)
    public Quiz getQuizWithQuestions(Long id) {
        return quizRepository.findByIdWithQuestions(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
    }

    @Transactional
    public QuizSubmission submitQuiz(Long studentId, Long quizId, Integer score, Integer timeSpent) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        double percentage = (score * 100.0) / quiz.getQuestions().size();
        boolean passed = quiz.getPassingScore() != null && score >= quiz.getPassingScore();

        QuizSubmission submission = QuizSubmission.builder()
                .student(student)
                .quiz(quiz)
                .score(score)
                .percentage(percentage)
                .timeSpent(timeSpent)
                .passed(passed)
                .takenAt(LocalDateTime.now())
                .build();

        return quizSubmissionRepository.save(submission);
    }

    @Transactional(readOnly = true)
    public List<QuizSubmission> getQuizSubmissionsByStudent(Long studentId) {
        return quizSubmissionRepository.findByStudentId(studentId);
    }
}