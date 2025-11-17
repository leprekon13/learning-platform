package com.example.learningplatform.service;

import com.example.learningplatform.entity.Quiz;
import com.example.learningplatform.entity.QuizSubmission;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.QuizRepository;
import com.example.learningplatform.repository.QuizSubmissionRepository;
import com.example.learningplatform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizSubmissionService {

    private final QuizSubmissionRepository quizSubmissionRepository;
    private final QuizRepository quizRepository;
    private final UserRepository userRepository;

    public QuizSubmission createSubmission(Long quizId, Long studentId, QuizSubmission submission) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new IllegalArgumentException("Тест не найден"));

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Студент не найден"));

        submission.setQuiz(quiz);
        submission.setStudent(student);
        submission.setTakenAt(LocalDateTime.now());

        return quizSubmissionRepository.save(submission);
    }

    public List<QuizSubmission> getSubmissionsByStudent(Long studentId) {
        return quizSubmissionRepository.findByStudentId(studentId);
    }

    public List<QuizSubmission> getSubmissionsByQuiz(Long quizId) {
        return quizSubmissionRepository.findByQuizId(quizId);
    }

    public QuizSubmission getSubmission(Long id) {
        return quizSubmissionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Отправленная работа не найдена"));
    }

    public void deleteSubmission(Long id) {
        if (!quizSubmissionRepository.existsById(id)) {
            throw new IllegalArgumentException("Отправленная работа не найдена");
        }
        quizSubmissionRepository.deleteById(id);
    }
}
