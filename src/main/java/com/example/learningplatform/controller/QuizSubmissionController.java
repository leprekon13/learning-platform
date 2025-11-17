package com.example.learningplatform.controller;

import com.example.learningplatform.entity.QuizSubmission;
import com.example.learningplatform.service.QuizSubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz-submissions")
@RequiredArgsConstructor
public class QuizSubmissionController {

    private final QuizSubmissionService quizSubmissionService;

    @PostMapping
    public QuizSubmission submitQuiz(
            @RequestParam Long quizId,
            @RequestParam Long studentId,
            @RequestBody QuizSubmission submission
    ) {
        return quizSubmissionService.createSubmission(quizId, studentId, submission);
    }

    @GetMapping("/{id}")
    public QuizSubmission getSubmission(@PathVariable Long id) {
        return quizSubmissionService.getSubmission(id);
    }

    @GetMapping("/quiz/{quizId}")
    public List<QuizSubmission> getSubmissionsByQuiz(@PathVariable Long quizId) {
        return quizSubmissionService.getSubmissionsByQuiz(quizId);
    }

    @GetMapping("/student/{studentId}")
    public List<QuizSubmission> getSubmissionsByStudent(@PathVariable Long studentId) {
        return quizSubmissionService.getSubmissionsByStudent(studentId);
    }

    @DeleteMapping("/{id}")
    public String deleteSubmission(@PathVariable Long id) {
        quizSubmissionService.deleteSubmission(id);
        return "Результат теста удалён";
    }
}
