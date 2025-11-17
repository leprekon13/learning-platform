package com.example.learningplatform.service;

import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.Module;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.ModuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModuleService {

    private final ModuleRepository moduleRepository;
    private final CourseRepository courseRepository;

    public Module createModule(Long courseId, Module module) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Курс не найден"));
        module.setCourse(course);
        return moduleRepository.save(module);
    }

    public List<Module> getModulesByCourse(Long courseId) {
        return moduleRepository.findByCourseId(courseId);
    }

    public List<Module> getAllModules() {
        return moduleRepository.findAll();
    }

    public Module getModule(Long id) {
        return moduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Модуль не найден"));
    }

    public Module updateModule(Long id, Module updated) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Модуль не найден"));

        module.setTitle(updated.getTitle());
        module.setOrderIndex(updated.getOrderIndex());

        return moduleRepository.save(module);
    }

    public void deleteModule(Long id) {
        if (!moduleRepository.existsById(id)) {
            throw new IllegalArgumentException("Модуль не найден");
        }
        moduleRepository.deleteById(id);
    }
}
