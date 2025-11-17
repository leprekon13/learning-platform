package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Question;
import com.example.learningplatform.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @PostMapping("/quiz/{quizId}")
    public Question create(
            @PathVariable Long quizId,
            @RequestBody Question question
    ) {
        return questionService.createQuestion(quizId, question);
    }

    @GetMapping("/{id}")
    public Question get(@PathVariable Long id) {
        return questionService.getQuestion(id);
    }

    @GetMapping("/quiz/{quizId}")
    public List<Question> getByQuiz(@PathVariable Long quizId) {
        return questionService.getQuestionsByQuiz(quizId);
    }

    @PutMapping("/{id}")
    public Question update(
            @PathVariable Long id,
            @RequestBody Question updated
    ) {
        return questionService.updateQuestion(id, updated);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return "Вопрос удалён";
    }
}
