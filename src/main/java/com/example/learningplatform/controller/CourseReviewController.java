package com.example.learningplatform.controller;

import com.example.learningplatform.entity.CourseReview;
import com.example.learningplatform.service.CourseReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course-reviews")
@RequiredArgsConstructor
public class CourseReviewController {

    private final CourseReviewService service;

    @PostMapping
    public CourseReview createReview(
            @RequestParam Long courseId,
            @RequestParam Long studentId,
            @RequestBody CourseReview review
    ) {
        return service.createReview(courseId, studentId, review);
    }

    @GetMapping("/{id}")
    public CourseReview getReview(@PathVariable Long id) {
        return service.getReview(id);
    }

    @GetMapping("/course/{courseId}")
    public List<CourseReview> getReviewsByCourse(@PathVariable Long courseId) {
        return service.getReviewsByCourse(courseId);
    }

    @DeleteMapping("/{id}")
    public String deleteReview(@PathVariable Long id) {
        service.deleteReview(id);
        return "Отзыв удалён";
    }
}
