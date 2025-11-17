package com.example.learningplatform.service;

import com.example.learningplatform.entity.Assignment;
import com.example.learningplatform.entity.Submission;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.AssignmentRepository;
import com.example.learningplatform.repository.SubmissionRepository;
import com.example.learningplatform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public Submission submit(Long assignmentId, Long studentId, Submission submission) {

        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new IllegalArgumentException("Задание не найдено"));

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Студент не найден"));

        boolean alreadySubmitted = submissionRepository.findAll().stream()
                .anyMatch(s ->
                        s.getAssignment().getId().equals(assignmentId) &&
                                s.getStudent().getId().equals(studentId)
                );

        if (alreadySubmitted) {
            throw new IllegalStateException("Студент уже отправил ответ на это задание");
        }

        submission.setAssignment(assignment);
        submission.setStudent(student);

        return submissionRepository.save(submission);
    }

    public Submission gradeSubmission(Long submissionId, Integer score) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new IllegalArgumentException("Ответ студента не найден"));

        submission.setScore(score);

        return submissionRepository.save(submission);
    }

    public Submission getSubmission(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ответ студента не найден"));
    }
}
