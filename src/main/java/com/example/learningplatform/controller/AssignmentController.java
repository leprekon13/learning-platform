package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Assignment;
import com.example.learningplatform.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @PostMapping("/lesson/{lessonId}")
    public Assignment createAssignment(
            @PathVariable Long lessonId,
            @RequestBody Assignment assignment
    ) {
        return assignmentService.createAssignment(lessonId, assignment);
    }

    @GetMapping("/{id}")
    public Assignment getAssignment(@PathVariable Long id) {
        return assignmentService.getAssignment(id);
    }

    @DeleteMapping("/{id}")
    public String deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return "Задание удалено";
    }
}
