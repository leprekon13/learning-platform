package com.example.learningplatform;

import com.example.learningplatform.entity.*;
import com.example.learningplatform.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
public class LearningPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearningPlatformApplication.class, args);
    }

    @Bean
    @Profile("!test")
    CommandLineRunner demoData(
            UserRepository userRepository,
            CategoryRepository categoryRepository,
            CourseRepository courseRepository,
            ModuleRepository moduleRepository,
            LessonRepository lessonRepository,
            AssignmentRepository assignmentRepository,
            EnrollmentRepository enrollmentRepository,
            QuizRepository quizRepository,
            QuizSubmissionRepository quizSubmissionRepository
    ) {
        return args -> {
            if (userRepository.count() > 0 || courseRepository.count() > 0) {
                return;
            }

            User teacher = new User();
            teacher.setName("Demo Teacher");
            teacher.setEmail("teacher@demo.local");
            teacher.setRole(Role.TEACHER);
            teacher = userRepository.save(teacher);

            User student = new User();
            student.setName("Demo Student");
            student.setEmail("student@demo.local");
            student.setRole(Role.STUDENT);
            student = userRepository.save(student);

            Category category = new Category();
            category.setName("Демо категория");
            category = categoryRepository.save(category);

            Course course = new Course();
            course.setTitle("Демо курс");
            course.setDescription("Курс для демонстрации работы системы");
            course.setTeacher(teacher);
            course.setCategory(category);
            course = courseRepository.save(course);

            com.example.learningplatform.entity.Module module =
                    new com.example.learningplatform.entity.Module();
            module.setTitle("Демо модуль");
            module.setCourse(course);
            module = moduleRepository.save(module);

            Lesson lesson = new Lesson();
            lesson.setTitle("Демо урок");
            lesson.setContent("Содержимое демо урока");
            lesson.setModule(module);
            lesson = lessonRepository.save(lesson);

            Assignment assignment = new Assignment();
            assignment.setTitle("Демо задание");
            assignment.setDescription("Сделать демо задание");
            assignment.setLesson(lesson);
            assignmentRepository.save(assignment);

            Enrollment enrollment = new Enrollment();
            enrollment.setStudent(student);
            enrollment.setCourse(course);
            enrollmentRepository.save(enrollment);

            Quiz quiz = new Quiz();
            quiz.setTitle("Демо тест");
            quiz.setModule(module);
            quiz = quizRepository.save(quiz);

            QuizSubmission quizSubmission = new QuizSubmission();
            quizSubmission.setQuiz(quiz);
            quizSubmission.setStudent(student);
            quizSubmission.setScore(10);
            quizSubmissionRepository.save(quizSubmission);
        };
    }
}