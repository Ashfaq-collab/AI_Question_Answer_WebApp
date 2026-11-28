package com.aiapp.ai_question_answer.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.List;
import java.util.Map;

@Component
public class GeminiClient {

    private final RestClient restClient;
    private final String model;

    public GeminiClient(
            @Qualifier("geminiRestClient") RestClient geminiRestClient,
            @Value("${gemini.api.model}") String model
    ) {
        this.restClient = geminiRestClient;
        this.model = model;
    }

    public String generateAnswer(String question) {

        // 1. Create request JSON
        Map<String, Object> requestBody = Map.of(
                "contents",
                List.of(
                        Map.of(
                                "parts",
                                List.of(
                                        Map.of("text", question)
                                )
                        )
                )
        );

        // 2. Send POST request to Gemini
        JsonNode response = restClient.post()
                .uri(
                        "/v1beta/models/{model}:generateContent",
                        model
                )
                .body(requestBody)
                .retrieve()
                .body(JsonNode.class);

        // 3. Extract generated answer
        if (response == null) {
            throw new IllegalStateException(
                    "Empty response received from Gemini"
            );
        }

        JsonNode parts = response
                .path("candidates")
                .path(0)
                .path("content")
                .path("parts");

        StringBuilder answer = new StringBuilder();

        for (JsonNode part : parts) {
            if (part.hasNonNull("text")) {
                answer.append(part.get("text").asText());
            }
        }

        if (answer.isEmpty()) {
            throw new IllegalStateException(
                    "Gemini returned no text answer"
            );
        }
        return answer.toString();
    }
}

