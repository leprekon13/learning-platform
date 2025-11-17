package com.example.learningplatform.service;

import com.example.learningplatform.entity.Module;
import com.example.learningplatform.entity.Question;
import com.example.learningplatform.entity.Quiz;
import com.example.learningplatform.repository.ModuleRepository;
import com.example.learningplatform.repository.QuestionRepository;
import com.example.learningplatform.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;
    private final ModuleRepository moduleRepository;
    private final QuestionRepository questionRepository;

    public Quiz createQuiz(Long moduleId, Quiz quiz) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new IllegalArgumentException("Модуль не найден"));

        quiz.setModule(module);
        return quizRepository.save(quiz);
    }

    public List<Quiz> getQuizzesByModule(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new IllegalArgumentException("Модуль не найден"));

        return module.getQuiz() == null
                ? List.of()
                : List.of(module.getQuiz());
    }

    public Question addQuestion(Long quizId, Question question) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new IllegalArgumentException("Тест не найден"));

        question.setQuiz(quiz);
        return questionRepository.save(question);
    }

    public Quiz getQuiz(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Тест не найден"));
    }

    public void deleteQuiz(Long id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Тест не найден"));

        quizRepository.delete(quiz);
    }
}
