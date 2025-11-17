package com.example.learningplatform;

import com.example.learningplatform.entity.Assignment;
import com.example.learningplatform.entity.Category;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.entity.Lesson;
import com.example.learningplatform.entity.Role;
import com.example.learningplatform.entity.Submission;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.CategoryRepository;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.LessonRepository;
import com.example.learningplatform.repository.ModuleRepository;
import com.example.learningplatform.repository.SubmissionRepository;
import com.example.learningplatform.repository.UserRepository;
import com.example.learningplatform.service.AssignmentService;
import com.example.learningplatform.service.SubmissionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
class SubmissionServiceIntegrationTest {

    @Autowired
    private SubmissionService submissionService;

    @Autowired
    private AssignmentService assignmentService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private SubmissionRepository submissionRepository;

    @Test
    void submitAndGradeAssignment() {
        User teacher = new User();
        teacher.setName("TeacherSub");
        teacher.setEmail("teacher_sub@example.com");
        teacher.setRole(Role.TEACHER);
        teacher = userRepository.save(teacher);

        User student = new User();
        student.setName("StudentSub");
        student.setEmail("student_sub@example.com");
        student.setRole(Role.STUDENT);
        student = userRepository.save(student);

        Category category = new Category();
        category.setName("Категория для Submission");
        category = categoryRepository.save(category);

        Course course = new Course();
        course.setTitle("Курс для Submission");
        course.setDescription("Описание курса для Submission");
        course.setCategory(category);
        course.setTeacher(teacher);
        course = courseRepository.save(course);

        com.example.learningplatform.entity.Module module = new com.example.learningplatform.entity.Module();
        module.setTitle("Модуль для Submission");
        module.setCourse(course);
        module = moduleRepository.save(module);

        Lesson lesson = new Lesson();
        lesson.setTitle("Урок для Submission");
        lesson.setContent("Содержимое урока");
        lesson.setModule(module);
        lesson = lessonRepository.save(lesson);

        Assignment assignment = new Assignment();
        assignment.setTitle("Домашнее задание");
        assignment.setDescription("Решить задачи");
        assignment = assignmentService.createAssignment(lesson.getId(), assignment);

        Submission submission = new Submission();
        submission.setContent("Моё решение");
        Submission submitted = submissionService.submit(assignment.getId(), student.getId(), submission);

        assertThat(submitted.getId()).isNotNull();
        assertThat(submitted.getAssignment().getId()).isEqualTo(assignment.getId());
        assertThat(submitted.getStudent().getId()).isEqualTo(student.getId());
        assertThat(submitted.getContent()).isEqualTo("Моё решение");

        Submission graded = submissionService.gradeSubmission(submitted.getId(), 95);
        assertThat(graded.getScore()).isEqualTo(95);

        Submission loaded = submissionService.getSubmission(submitted.getId());
        assertThat(loaded.getScore()).isEqualTo(95);

        assertThat(submissionRepository.findById(submitted.getId())).isPresent();
    }
}