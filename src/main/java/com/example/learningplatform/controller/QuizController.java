package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Question;
import com.example.learningplatform.entity.Quiz;
import com.example.learningplatform.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @PostMapping
    public Quiz createQuiz(
            @RequestParam Long moduleId,
            @RequestBody Quiz quiz
    ) {
        return quizService.createQuiz(moduleId, quiz);
    }

    @GetMapping("/{id}")
    public Quiz getQuiz(@PathVariable Long id) {
        return quizService.getQuiz(id);
    }

    @GetMapping("/module/{moduleId}")
    public List<Quiz> getQuizzesByModule(@PathVariable Long moduleId) {
        return quizService.getQuizzesByModule(moduleId);
    }

    @PostMapping("/{quizId}/questions")
    public Question addQuestion(
            @PathVariable Long quizId,
            @RequestBody Question question
    ) {
        return quizService.addQuestion(quizId, question);
    }

    @DeleteMapping("/{id}")
    public String deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return "Тест удалён";
    }
}
