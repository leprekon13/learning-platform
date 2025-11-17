package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Module;
import com.example.learningplatform.service.ModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modules")
@RequiredArgsConstructor
public class ModuleController {

    private final ModuleService moduleService;

    @PostMapping
    public Module createModule(
            @RequestParam Long courseId,
            @RequestBody Module module
    ) {
        return moduleService.createModule(courseId, module);
    }

    @GetMapping("/{id}")
    public Module getModule(@PathVariable Long id) {
        return moduleService.getModule(id);
    }

    @GetMapping
    public List<Module> getAllModules() {
        return moduleService.getAllModules();
    }

    @DeleteMapping("/{id}")
    public String deleteModule(@PathVariable Long id) {
        moduleService.deleteModule(id);
        return "Модуль удалён";
    }

    @GetMapping("/by-course/{courseId}")
    public List<Module> getModulesByCourse(@PathVariable Long courseId) {
        return moduleService.getModulesByCourse(courseId);
    }
}
