package com.example.learningplatform.service;

import com.example.learningplatform.entity.AnswerOption;
import com.example.learningplatform.entity.Question;
import com.example.learningplatform.repository.AnswerOptionRepository;
import com.example.learningplatform.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnswerOptionService {

    private final AnswerOptionRepository answerOptionRepository;
    private final QuestionRepository questionRepository;

    public AnswerOption createAnswerOption(Long questionId, AnswerOption option) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new IllegalArgumentException("Вопрос не найден"));

        option.setQuestion(question);
        return answerOptionRepository.save(option);
    }

    public AnswerOption getAnswerOption(Long id) {
        return answerOptionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Вариант ответа не найден"));
    }

    public List<AnswerOption> getOptionsByQuestion(Long questionId) {
        return answerOptionRepository.findByQuestionId(questionId);
    }

    public AnswerOption updateAnswerOption(Long id, AnswerOption update) {
        AnswerOption option = answerOptionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Вариант ответа не найден"));

        option.setText(update.getText());
        option.setCorrect(update.isCorrect());

        return answerOptionRepository.save(option);
    }

    public void deleteAnswerOption(Long id) {
        if (!answerOptionRepository.existsById(id)) {
            throw new IllegalArgumentException("Вариант ответа не найден");
        }
        answerOptionRepository.deleteById(id);
    }
}
