package com.example.learningplatform.service;

import com.example.learningplatform.entity.Question;
import com.example.learningplatform.entity.Quiz;
import com.example.learningplatform.repository.QuestionRepository;
import com.example.learningplatform.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;

    public Question createQuestion(Long quizId, Question question) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new IllegalArgumentException("Тест не найден"));
        question.setQuiz(quiz);
        return questionRepository.save(question);
    }

    public Question getQuestion(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Вопрос не найден"));
    }

    public List<Question> getQuestionsByQuiz(Long quizId) {
        return questionRepository.findAll()
                .stream()
                .filter(q -> q.getQuiz() != null && q.getQuiz().getId().equals(quizId))
                .toList();
    }

    public Question updateQuestion(Long id, Question updated) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Вопрос не найден"));
        question.setText(updated.getText());
        question.setOptions(updated.getOptions());
        return questionRepository.save(question);
    }

    public void deleteQuestion(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new IllegalArgumentException("Вопрос не найден");
        }
        questionRepository.deleteById(id);
    }
}
