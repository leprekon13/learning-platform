package com.example.learningplatform.controller;

import com.example.learningplatform.entity.LessonMaterial;
import com.example.learningplatform.service.LessonMaterialService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/materials")
@RequiredArgsConstructor
public class LessonMaterialController {

    private final LessonMaterialService lessonMaterialService;

    @PostMapping("/lesson/{lessonId}")
    public LessonMaterial createMaterial(
            @PathVariable Long lessonId,
            @RequestBody LessonMaterial material
    ) {
        return lessonMaterialService.createMaterial(lessonId, material);
    }

    @GetMapping("/lesson/{lessonId}")
    public List<LessonMaterial> getMaterialsByLesson(@PathVariable Long lessonId) {
        return lessonMaterialService.getMaterialsByLesson(lessonId);
    }

    @GetMapping("/{id}")
    public LessonMaterial getMaterial(@PathVariable Long id) {
        return lessonMaterialService.getMaterial(id);
    }

    @DeleteMapping("/{id}")
    public String deleteMaterial(@PathVariable Long id) {
        lessonMaterialService.deleteMaterial(id);
        return "Материал удалён";
    }
}
