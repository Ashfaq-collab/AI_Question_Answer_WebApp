package com.aiapp.ai_question_answer.controller;

import com.aiapp.ai_question_answer.dto.AnswerResponse;
import com.aiapp.ai_question_answer.dto.QuestionRequest;
import com.aiapp.ai_question_answer.service.AIQuestionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/qa")
public class AIQuestionController {

    private final AIQuestionService aiQuestionService;

    public AIQuestionController(
            AIQuestionService aiQuestionService
    ) {
        this.aiQuestionService = aiQuestionService;
    }

    @PostMapping("/ask")
    public AnswerResponse askQuestion(
            @Valid @RequestBody QuestionRequest request
    ) {
        return aiQuestionService.askQuestion(request);
    }
}
