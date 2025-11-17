package com.example.learningplatform;

import com.example.learningplatform.entity.Category;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.Quiz;
import com.example.learningplatform.entity.QuizSubmission;
import com.example.learningplatform.entity.Role;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.CategoryRepository;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.ModuleRepository;
import com.example.learningplatform.repository.QuizSubmissionRepository;
import com.example.learningplatform.repository.UserRepository;
import com.example.learningplatform.service.QuizService;
import com.example.learningplatform.service.QuizSubmissionService;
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
class QuizSubmissionServiceIntegrationTest {

    @Autowired
    private QuizService quizService;

    @Autowired
    private QuizSubmissionService quizSubmissionService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private QuizSubmissionRepository quizSubmissionRepository;

    @Test
    void createQuizAndSubmitResult() {
        User teacher = new User();
        teacher.setName("TeacherQuiz");
        teacher.setEmail("teacher_quiz@example.com");
        teacher.setRole(Role.TEACHER);
        teacher = userRepository.save(teacher);

        User student = new User();
        student.setName("StudentQuiz");
        student.setEmail("student_quiz@example.com");
        student.setRole(Role.STUDENT);
        student = userRepository.save(student);

        Category category = new Category();
        category.setName("Категория для Quiz");
        category = categoryRepository.save(category);

        Course course = new Course();
        course.setTitle("Курс для Quiz");
        course.setDescription("Описание курса для Quiz");
        course.setTeacher(teacher);
        course.setCategory(category);
        course = courseRepository.save(course);

        com.example.learningplatform.entity.Module module = new com.example.learningplatform.entity.Module();
        module.setTitle("Модуль для Quiz");
        module.setCourse(course);
        module = moduleRepository.save(module);

        Quiz quiz = new Quiz();
        quiz.setTitle("Тест по курсу");
        quiz = quizService.createQuiz(module.getId(), quiz);

        QuizSubmission submission = new QuizSubmission();
        submission.setScore(8);
        QuizSubmission saved = quizSubmissionService.createSubmission(quiz.getId(), student.getId(), submission);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getQuiz().getId()).isEqualTo(quiz.getId());
        assertThat(saved.getStudent().getId()).isEqualTo(student.getId());
        assertThat(saved.getScore()).isEqualTo(8);

        List<QuizSubmission> byStudent = quizSubmissionService.getSubmissionsByStudent(student.getId());
        assertThat(byStudent).hasSize(1);
        assertThat(byStudent.get(0).getQuiz().getId()).isEqualTo(quiz.getId());

        List<QuizSubmission> byQuiz = quizSubmissionService.getSubmissionsByQuiz(quiz.getId());
        assertThat(byQuiz).hasSize(1);
        assertThat(byQuiz.get(0).getStudent().getId()).isEqualTo(student.getId());

        QuizSubmission loaded = quizSubmissionService.getSubmission(saved.getId());
        assertThat(loaded.getScore()).isEqualTo(8);

        quizSubmissionService.deleteSubmission(saved.getId());
        assertThat(quizSubmissionRepository.findAll()).isEmpty();
    }
}