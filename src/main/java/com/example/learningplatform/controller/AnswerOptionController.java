package com.example.learningplatform.controller;

import com.example.learningplatform.entity.AnswerOption;
import com.example.learningplatform.service.AnswerOptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/answer-options")
@RequiredArgsConstructor
public class AnswerOptionController {

    private final AnswerOptionService service;

    @PostMapping("/{questionId}")
    public AnswerOption create(
            @PathVariable Long questionId,
            @RequestBody AnswerOption option
    ) {
        return service.createAnswerOption(questionId, option);
    }

    @GetMapping("/{id}")
    public AnswerOption get(@PathVariable Long id) {
        return service.getAnswerOption(id);
    }

    @GetMapping("/question/{questionId}")
    public List<AnswerOption> getByQuestion(@PathVariable Long questionId) {
        return service.getOptionsByQuestion(questionId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteAnswerOption(id);
        return "Вариант ответа удалён";
    }
}
