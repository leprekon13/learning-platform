# Learning Platform

Учебная платформа для онлайн‑курсов по ORM/Hibernate и Spring Boot.  
Проект позволяет:

- управлять курсами, модулями, уроками и материалами;
- регистрировать пользователей (студенты/преподаватели);
- записывать студентов на курсы;
- задавать домашние задания и принимать решения;
- проводить тесты (quiz) и сохранять результаты;
- работать через REST API.

## Стек технологий

- Java 21
- Spring Boot 3.3.4
    - Spring Web
    - Spring Data JPA
- Hibernate / JPA
- PostgreSQL (основная БД)
- H2 (для интеграционных тестов, профиль `test`)
- Maven

---

## Запуск проекта

### 1. Настройка PostgreSQL

Создай базу данных, например:
sql CREATE DATABASE home;
В `src/main/resources/application.yml` уже есть подключение:
yaml spring: datasource: url: jdbc:postgresql://localhost:5432/home
- username: diman 
- password: rubanov
- jpa: hibernate: ddl-auto: update properties: hibernate: dialect: org.hibernate.dialect.PostgreSQLDialect format_sql: true show-sql: true
При необходимости поменяй `url`, `username`, `password` под себя.

### 2. Сборка и тесты

Запуск интеграционных тестов:
bash mvn test
Тесты используют H2 и профиль `test` (`application-test.yml`), реальный PostgreSQL для них не нужен.

### 3. Запуск приложения
bash mvn spring-boot:run
Приложение поднимется на `http://localhost:8080`.

При первом запуске (в профиле, отличном от `test`) `CommandLineRunner` создаёт демо‑данные:

- преподаватель и студент;
- категория и демо‑курс;
- модуль, урок, задание;
- запись студента на курс;
- тест и результат прохождения теста.

---

## Профили и БД

- Основной профиль (по умолчанию) — PostgreSQL, настройки в `application.yml`.
- Профиль `test` — H2 in‑memory, настройки в `src/test/resources/application-test.yml`.

Интеграционные тесты помечены `@ActiveProfiles("test")`, демо‑данные при этом **не** создаются.

---

## Структура проекта

- `com.example.learningplatform.entity` — сущности JPA.
- `com.example.learningplatform.repository` — Spring Data JPA репозитории.
- `com.example.learningplatform.service` — бизнес‑логика.
- `com.example.learningplatform.controller` — REST‑контроллеры.
- `com.example.learningplatform.config` — конфигурация (глобальный обработчик ошибок).
- `src/test/java` — интеграционные тесты.

---

## Обработка ошибок

Класс `GlobalExceptionHandler`:

- `IllegalArgumentException` → HTTP 404 (Not Found), JSON с сообщением.
- `IllegalStateException` → HTTP 409 (Conflict).
- все остальные ошибки → HTTP 500 (Internal Server Error).

Формат ошибки:
json { "timestamp": "2025-11-17T21:10:29.410", "status": 404, "error": "Not Found", "message": "Курс не найден" }

---

## Основные сущности и связи (кратко)

- `User` — пользователь (STUDENT, TEACHER, ADMIN).
- `Profile` — профиль пользователя (1–1 с User).
- `Course` — курс (категория, преподаватель, модули, отзывы, теги).
- `Category` — категория курсов.
- `Module` — модуль внутри курса (уроки, один Quiz).
- `Lesson` — урок (материалы, задания).
- `LessonMaterial` — дополнительные материалы урока.
- `Assignment` — задание к уроку.
- `Submission` — решение задания студентом.
- `Enrollment` — запись студента на курс.
- `Quiz` — тест по модулю.
- `Question` — вопрос теста.
- `AnswerOption` — вариант ответа.
- `QuizSubmission` — результат прохождения теста.
- `CourseReview` — отзыв на курс.
- `Tag` — тег курса.

Коллекции (`@OneToMany`, `@ManyToMany`) настроены как lazy, что демонстрируется в тесте `LazyLoadingIntegrationTest`.

---

## REST API (основные эндпоинты)

Все ответы/запросы — JSON.

### Пользователи

`/api/users`

- `POST /api/users` — создать пользователя.

  Пример тела:

  ```json
  {
    "name": "Alice",
    "email": "alice@example.com",
    "role": "STUDENT"
  }
  ```

- `GET /api/users/{id}` — получить пользователя по ID.
- `GET /api/users` — список всех пользователей.
- `DELETE /api/users/{id}` — удалить пользователя.

---

### Курсы и модули

`/courses`

- `POST /courses?teacherId={teacherId}&categoryId={categoryId}` — создать курс.

  ```json
  {
    "title": "Основы Hibernate",
    "description": "Курс о работе с ORM"
  }
  ```

- `GET /courses/{id}` — получить курс.
- `GET /courses` — список курсов.
- `DELETE /courses/{id}` — удалить курс.
- `POST /courses/{courseId}/assign-teacher/{teacherId}` — назначить преподавателя.
- `POST /courses/{courseId}/assign-category/{categoryId}` — изменить категорию.

`/modules`

- `POST /modules?courseId={courseId}` — создать модуль для курса.
- `GET /modules/{id}` — получить модуль.
- `GET /modules` — список модулей.
- `GET /modules/by-course/{courseId}` — модули по курсу.
- `DELETE /modules/{id}` — удалить модуль.

`/lessons`

- `POST /lessons?moduleId={moduleId}` — создать урок.
- `GET /lessons/{id}` — получить урок.
- `GET /lessons/module/{moduleId}` — уроки модуля.
- `PUT /lessons/{id}` — обновить урок.
- `DELETE /lessons/{id}` — удалить урок.

---

### Материалы урока

`/materials`

- `POST /materials/lesson/{lessonId}` — создать материал для урока.
- `GET /materials/{id}` — получить материал.
- `GET /materials/lesson/{lessonId}` — материалы урока.
- `DELETE /materials/{id}` — удалить материал.

---

### Запись на курс

`/enrollments`

- `POST /enrollments/enroll?courseId={courseId}&studentId={studentId}` — записать студента на курс.
- `DELETE /enrollments/unenroll?courseId={courseId}&studentId={studentId}` — отписать студента.
- `GET /enrollments/by-course/{courseId}` — записи по курсу.
- `GET /enrollments/by-student/{studentId}` — записи по студенту.

---

### Задания и решения

`/assignments`

- `POST /assignments/lesson/{lessonId}` — создать задание к уроку.
- `GET /assignments/{id}` — получить задание.
- `DELETE /assignments/{id}` — удалить задание.

`/submissions`

- `POST /submissions?assignmentId={assignmentId}&studentId={studentId}` — отправить решение на задание.

  ```json
  {
    "content": "Моё решение"
  }
  ```

- `POST /submissions/{submissionId}/grade?grade=95` — выставить оценку.
- `GET /submissions/{id}` — получить решение.

---

### Тесты (Quiz)

`/quizzes`

- `POST /quizzes?moduleId={moduleId}` — создать тест для модуля.
- `GET /quizzes/{id}` — получить тест.
- `GET /quizzes/module/{moduleId}` — получить тесты по модулю.
- `DELETE /quizzes/{id}` — удалить тест.

`/questions`

- `POST /questions/quiz/{quizId}` — добавить вопрос к тесту.
- `GET /questions/{id}` — получить вопрос.
- `GET /questions/quiz/{quizId}` — вопросы теста.
- `PUT /questions/{id}` — обновить вопрос.
- `DELETE /questions/{id}` — удалить вопрос.

`/answer-options`

- `POST /answer-options/{questionId}` — добавить вариант ответа.
- `GET /answer-options/{id}` — получить вариант.
- `GET /answer-options/question/{questionId}` — варианты по вопросу.
- `DELETE /answer-options/{id}` — удалить вариант.

`/quiz-submissions`

- `POST /quiz-submissions?quizId={quizId}&studentId={studentId}` — сохранить результат прохождения теста.

  ```json
  {
    "score": 8
  }
  ```

- `GET /quiz-submissions/{id}` — получить результат.
- `GET /quiz-submissions/quiz/{quizId}` — результаты по тесту.
- `GET /quiz-submissions/student/{studentId}` — результаты по студенту.
- `DELETE /quiz-submissions/{id}` — удалить результат.

---

### Отзывы и теги

`/course-reviews`

- `POST /course-reviews?courseId={courseId}&studentId={studentId}` — добавить отзыв.
- `GET /course-reviews/{id}` — получить отзыв.
- `GET /course-reviews/course/{courseId}` — отзывы по курсу.
- `DELETE /course-reviews/{id}` — удалить отзыв.

`/tags`

- `POST /tags` — создать тег.
- `GET /tags/{id}` — получить тег.
- `GET /tags` — список тегов.
- `PUT /tags/{id}` — обновить тег.
- `DELETE /tags/{id}` — удалить тег.

---

## Тесты

Интеграционные тесты (`@SpringBootTest`, профиль `test`):

- `CourseServiceIntegrationTest`
- `EnrollmentServiceIntegrationTest`
- `SubmissionServiceIntegrationTest`
- `QuizSubmissionServiceIntegrationTest`
- `LazyLoadingIntegrationTest` — демонстрирует `LazyInitializationException` при доступе к lazy‑коллекции вне транзакции.

Запуск:
bash mvn test
---

## Как использовать проект при проверке

1. Поднять PostgreSQL и настроить `application.yml`.
2. Запустить приложение `mvn spring-boot:run`.
3. Через Postman/Insomnia/curl:
    - создать пользователя преподавателя и студента (или использовать демо‑данные);
    - создать курс, модуль, урок и задание;
    - записать студента на курс;
    - отправить решение и оценить;
    - создать тест и сохранить результат теста.

Проект готов к проверке «из коробки»: при первом запуске автоматически создаётся демо‑курс и связанные сущности, а тесты работают на отдельном in‑memory профиле.