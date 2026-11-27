package com.aiapp.ai_question_answer.dto;

import com.aiapp.ai_question_answer.enums.AIProvider;
import lombok.Getter;

@Getter
public class AnswerResponse {
    private String answer;
    private AIProvider provider;
    private String model;

    public AnswerResponse(
            String answer,
            AIProvider provider,
            String model
    ) {
        this.answer = answer;
        this.provider = provider;
        this.model = model;
    }
}
