package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Course;
import com.example.learningplatform.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public Course createCourse(
            @RequestParam Long teacherId,
            @RequestParam Long categoryId,
            @RequestBody Course course
    ) {
        return courseService.createCourse(teacherId, categoryId, course);
    }

    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id) {
        return courseService.getCourse(id);
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "Курс удалён";
    }

    @PostMapping("/{courseId}/assign-teacher/{teacherId}")
    public Course assignTeacher(
            @PathVariable Long courseId,
            @PathVariable Long teacherId
    ) {
        return courseService.assignTeacher(courseId, teacherId);
    }

    @PostMapping("/{courseId}/assign-category/{categoryId}")
    public Course assignCategory(
            @PathVariable Long courseId,
            @PathVariable Long categoryId
    ) {
        return courseService.assignCategory(courseId, categoryId);
    }
}
