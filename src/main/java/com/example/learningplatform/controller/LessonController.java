package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Lesson;
import com.example.learningplatform.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    @PostMapping
    public Lesson createLesson(
            @RequestParam Long moduleId,
            @RequestBody Lesson lesson
    ) {
        return lessonService.createLesson(moduleId, lesson);
    }

    @GetMapping("/{id}")
    public Lesson getLesson(@PathVariable Long id) {
        return lessonService.getLesson(id);
    }

    @GetMapping("/module/{moduleId}")
    public List<Lesson> getLessonsByModule(@PathVariable Long moduleId) {
        return lessonService.getLessonsByModule(moduleId);
    }

    @PutMapping("/{id}")
    public Lesson updateLesson(
            @PathVariable Long id,
            @RequestBody Lesson updated
    ) {
        return lessonService.updateLesson(id, updated);
    }

    @DeleteMapping("/{id}")
    public String deleteLesson(@PathVariable Long id) {
        lessonService.deleteLesson(id);
        return "Урок удалён";
    }
}
