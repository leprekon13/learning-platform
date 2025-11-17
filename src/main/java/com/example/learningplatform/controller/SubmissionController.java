package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Submission;
import com.example.learningplatform.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public Submission submit(
            @RequestParam Long assignmentId,
            @RequestParam Long studentId,
            @RequestBody Submission submission
    ) {
        return submissionService.submit(assignmentId, studentId, submission);
    }

    @PostMapping("/{submissionId}/grade")
    public Submission gradeSubmission(
            @PathVariable Long submissionId,
            @RequestParam Integer grade
    ) {
        return submissionService.gradeSubmission(submissionId, grade);
    }

    @GetMapping("/{id}")
    public Submission getSubmission(@PathVariable Long id) {
        return submissionService.getSubmission(id);
    }
}
