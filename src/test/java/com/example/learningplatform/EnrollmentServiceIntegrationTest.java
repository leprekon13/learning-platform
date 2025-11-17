package com.example.learningplatform;

import com.example.learningplatform.entity.Category;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.Enrollment;
import com.example.learningplatform.entity.EnrollmentStatus;
import com.example.learningplatform.entity.Role;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.CategoryRepository;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.EnrollmentRepository;
import com.example.learningplatform.repository.UserRepository;
import com.example.learningplatform.service.CourseService;
import com.example.learningplatform.service.EnrollmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
class EnrollmentServiceIntegrationTest {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Test
    void enrollAndUnenrollStudent() {
        User teacher = new User();
        teacher.setName("TeacherEnroll");
        teacher.setEmail("teacher_enroll@example.com");
        teacher.setRole(Role.TEACHER);
        teacher = userRepository.save(teacher);

        User student = new User();
        student.setName("StudentEnroll");
        student.setEmail("student_enroll@example.com");
        student.setRole(Role.STUDENT);
        student = userRepository.save(student);

        Category category = new Category();
        category.setName("Категория для Enrollment");
        category = categoryRepository.save(category);

        Course course = new Course();
        course.setTitle("Курс для Enrollment");
        course.setDescription("Описание курса для Enrollment");
        course = courseService.createCourse(teacher.getId(), category.getId(), course);

        Enrollment enrollment = enrollmentService.enrollStudent(course.getId(), student.getId());
        assertThat(enrollment.getId()).isNotNull();
        assertThat(enrollment.getStatus()).isEqualTo(EnrollmentStatus.ACTIVE);
        assertThat(enrollment.getCourse().getId()).isEqualTo(course.getId());
        assertThat(enrollment.getStudent().getId()).isEqualTo(student.getId());

        List<Enrollment> byCourse = enrollmentService.getEnrollmentsByCourse(course.getId());
        assertThat(byCourse).hasSize(1);
        assertThat(byCourse.get(0).getStudent().getId()).isEqualTo(student.getId());

        List<Enrollment> byStudent = enrollmentService.getEnrollmentsByStudent(student.getId());
        assertThat(byStudent).hasSize(1);
        assertThat(byStudent.get(0).getCourse().getId()).isEqualTo(course.getId());

        enrollmentService.unenrollStudent(course.getId(), student.getId());
        assertThat(enrollmentRepository.findAll()).isEmpty();
    }
}