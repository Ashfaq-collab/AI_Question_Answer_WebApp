package com.aiapp.ai_question_answer.service;

import com.aiapp.ai_question_answer.client.GeminiClient;
import com.aiapp.ai_question_answer.dto.AnswerResponse;
import com.aiapp.ai_question_answer.dto.QuestionRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import static com.aiapp.ai_question_answer.enums.AIProvider.GEMINI;

@Service
public class AIQuestionService {

    private final GeminiClient geminiClient;
    private final String model;

    public AIQuestionService(
            GeminiClient geminiClient,
            @Value("${gemini.api.model}") String model
    ) {
        this.geminiClient = geminiClient;
        this.model = model;
    }

    public AnswerResponse askQuestion(QuestionRequest request) {

        String answer = switch (request.getProvider()) {

            case GEMINI -> geminiClient.generateAnswer(
                    request.getQuestion()
            );
        };

        return new AnswerResponse(
                answer,
                request.getProvider(),
                model
        );
    }
}
