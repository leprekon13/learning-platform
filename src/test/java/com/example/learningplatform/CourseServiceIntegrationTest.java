package com.example.learningplatform;

import com.example.learningplatform.entity.Category;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.Role;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.CategoryRepository;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.UserRepository;
import com.example.learningplatform.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
class CourseServiceIntegrationTest {

    @Autowired
    private CourseService courseService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void createAndGetCourse() {
        User teacher = new User();
        teacher.setName("Teacher");
        teacher.setEmail("teacher_it_test@example.com");
        teacher.setRole(Role.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category();
        category.setName("Интеграционные тесты");
        category = categoryRepository.save(category);

        Course course = new Course();
        course.setTitle("Курс по тестированию");
        course.setDescription("Описание курса по интеграционным тестам");

        Course created = courseService.createCourse(teacher.getId(), category.getId(), course);

        assertThat(created.getId()).isNotNull();

        Course loaded = courseService.getCourse(created.getId());
        assertThat(loaded.getTitle()).isEqualTo("Курс по тестированию");
        assertThat(loaded.getTeacher().getId()).isEqualTo(teacher.getId());
        assertThat(loaded.getCategory().getId()).isEqualTo(category.getId());
    }
}