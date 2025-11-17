package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Enrollment;
import com.example.learningplatform.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/enroll")
    public Enrollment enrollStudent(
            @RequestParam Long courseId,
            @RequestParam Long studentId
    ) {
        return enrollmentService.enrollStudent(courseId, studentId);
    }

    @DeleteMapping("/unenroll")
    public String unenrollStudent(
            @RequestParam Long courseId,
            @RequestParam Long studentId
    ) {
        enrollmentService.unenrollStudent(courseId, studentId);
        return "Студент успешно отписан от курса";
    }

    @GetMapping("/by-course/{courseId}")
    public List<Enrollment> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return enrollmentService.getEnrollmentsByCourse(courseId);
    }

    @GetMapping("/by-student/{studentId}")
    public List<Enrollment> getEnrollmentsByStudent(@PathVariable Long studentId) {
        return enrollmentService.getEnrollmentsByStudent(studentId);
    }
}
