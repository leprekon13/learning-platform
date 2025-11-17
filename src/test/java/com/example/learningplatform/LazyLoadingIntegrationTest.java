package com.example.learningplatform;

import com.example.learningplatform.entity.Category;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.Lesson;
import com.example.learningplatform.entity.Module;
import com.example.learningplatform.entity.Role;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.CategoryRepository;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.LessonRepository;
import com.example.learningplatform.repository.ModuleRepository;
import com.example.learningplatform.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
class LazyLoadingIntegrationTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void accessingLazyCollectionOutsideTransactionThrowsException() {
        Long courseId = createCourseWithModuleAndLesson();

        Course detachedCourse = loadCourseAndDetach(courseId);

        assertThatThrownBy(() -> detachedCourse.getModules().size())
                .isInstanceOf(LazyInitializationException.class);
    }

    @Transactional
    Long createCourseWithModuleAndLesson() {
        User teacher = new User();
        teacher.setName("TeacherLazy");
        teacher.setEmail("teacher_lazy@example.com");
        teacher.setRole(Role.TEACHER);
        teacher = userRepository.save(teacher);

        Category category = new Category();
        category.setName("Категория для Lazy");
        category = categoryRepository.save(category);

        Course course = new Course();
        course.setTitle("Курс для проверки lazy");
        course.setDescription("Описание курса для проверки ленивой загрузки");
        course.setTeacher(teacher);
        course.setCategory(category);
        course = courseRepository.save(course);

        Module module = new Module();
        module.setTitle("Модуль 1");
        module.setCourse(course);
        module = moduleRepository.save(module);

        Lesson lesson = new Lesson();
        lesson.setTitle("Урок 1");
        lesson.setContent("Содержимое урока");
        lesson.setModule(module);
        lessonRepository.save(lesson);

        return course.getId();
    }

    @Transactional
    Course loadCourseAndDetach(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Курс не найден"));

        entityManager.detach(course);
        return course;
    }
}