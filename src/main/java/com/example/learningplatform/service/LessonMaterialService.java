package com.example.learningplatform.service;

import com.example.learningplatform.entity.Lesson;
import com.example.learningplatform.entity.LessonMaterial;
import com.example.learningplatform.repository.LessonMaterialRepository;
import com.example.learningplatform.repository.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonMaterialService {

    private final LessonMaterialRepository lessonMaterialRepository;
    private final LessonRepository lessonRepository;

    public LessonMaterial createMaterial(Long lessonId, LessonMaterial material) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new IllegalArgumentException("Урок не найден"));
        material.setLesson(lesson);
        return lessonMaterialRepository.save(material);
    }

    public List<LessonMaterial> getMaterialsByLesson(Long lessonId) {
        return lessonMaterialRepository.findByLessonId(lessonId);
    }

    public LessonMaterial getMaterial(Long id) {
        return lessonMaterialRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Материал не найден"));
    }

    public void deleteMaterial(Long id) {
        if (!lessonMaterialRepository.existsById(id)) {
            throw new IllegalArgumentException("Материал не найден");
        }
        lessonMaterialRepository.deleteById(id);
    }
}
