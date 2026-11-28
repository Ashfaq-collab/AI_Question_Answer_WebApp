package com.aiapp.ai_question_answer.service;

import com.aiapp.ai_question_answer.client.GeminiClient;
import com.aiapp.ai_question_answer.client.GroqClient;
import com.aiapp.ai_question_answer.dto.AnswerResponse;
import com.aiapp.ai_question_answer.dto.QuestionRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import static com.aiapp.ai_question_answer.enums.AIProvider.GEMINI;

@Service
public class AIQuestionService {

    private final GeminiClient geminiClient;
    private final GroqClient groqClient;

    private final String geminiModel;
    private final String groqModel;

    public AIQuestionService(
            GeminiClient geminiClient,
            GroqClient groqClient,
            @Value("${gemini.api.model}") String geminiModel,
            @Value("${groq.api.model}") String groqModel
    ) {
        this.geminiClient = geminiClient;
        this.groqClient = groqClient;
        this.geminiModel = geminiModel;
        this.groqModel = groqModel;
    }

    public AnswerResponse askQuestion(QuestionRequest request) {

        String answer;
        String selectedModel;

        switch (request.getProvider()) {

            case GEMINI -> {
                answer = geminiClient.generateAnswer(
                        request.getQuestion()
                );

                selectedModel = geminiModel;
            }

            case GROQ -> {
                answer = groqClient.generateAnswer(
                        request.getQuestion()
                );

                selectedModel = groqModel;
            }

            default -> throw new IllegalArgumentException(
                    "Unsupported AI provider"
            );
        }

        return new AnswerResponse(
                answer,
                request.getProvider(),
                selectedModel
        );
    }
}