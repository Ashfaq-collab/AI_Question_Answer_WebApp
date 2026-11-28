package com.aiapp.ai_question_answer.client;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

@Component
public class GroqClient {

    private final RestClient restClient;
    private final String model;

    public GroqClient(
            @Qualifier("groqRestClient") RestClient groqRestClient,
            @Value("${groq.api.model}") String model
    ) {
        this.restClient = groqRestClient;
        this.model = model;
    }

    public String generateAnswer(String question) {

        // 1. Create request JSON
        Map<String, Object> requestBody = Map.of(
                "model", model,
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content", question
                        )
                )
        );

        // 2. Send POST request to Groq
        JsonNode response = restClient.post()
                .uri("/chat/completions")
                .body(requestBody)
                .retrieve()
                .body(JsonNode.class);

        // 3. Validate response
        if (response == null) {
            throw new IllegalStateException(
                    "Empty response received from Groq"
            );
        }

        // 4. Extract generated answer
        String answer = response
                .path("choices")
                .path(0)
                .path("message")
                .path("content")
                .asText("");

        if (answer.isBlank()) {
            throw new IllegalStateException(
                    "Groq returned no text answer"
            );
        }

        return answer;
    }
}
