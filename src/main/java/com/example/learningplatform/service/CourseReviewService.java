package com.example.learningplatform.service;

import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.CourseReview;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.CourseReviewRepository;
import com.example.learningplatform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseReviewService {

    private final CourseReviewRepository courseReviewRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public CourseReview createReview(Long courseId, Long studentId, CourseReview review) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Курс не найден"));

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Студент не найден"));

        review.setCourse(course);
        review.setStudent(student);
        review.setCreatedAt(LocalDateTime.now());

        return courseReviewRepository.save(review);
    }

    public List<CourseReview> getReviewsByCourse(Long courseId) {
        return courseReviewRepository.findByCourseId(courseId);
    }

    public CourseReview getReview(Long id) {
        return courseReviewRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Отзыв не найден"));
    }

    public void deleteReview(Long id) {
        if (!courseReviewRepository.existsById(id)) {
            throw new IllegalArgumentException("Отзыв не найден");
        }
        courseReviewRepository.deleteById(id);
    }
}
