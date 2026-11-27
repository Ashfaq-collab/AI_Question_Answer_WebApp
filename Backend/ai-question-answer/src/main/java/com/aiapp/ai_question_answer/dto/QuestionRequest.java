package com.aiapp.ai_question_answer.dto;

import com.aiapp.ai_question_answer.enums.AIProvider;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class QuestionRequest {
    @NotBlank(message = "Question cannot be empty")
    @Size(max = 2000, message = "Question cannot exceed 2000 characters")
    private String question;

    @NotNull(message = "AI provider is required")
    private AIProvider provider;
}
