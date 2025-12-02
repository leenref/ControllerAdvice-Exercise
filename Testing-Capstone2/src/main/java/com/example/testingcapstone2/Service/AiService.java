package com.example.testingcapstone2.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AiService {

    @Value("${openai.api.key}")
    private String apiKey;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.openai.com/v1")
            .build();


    @Data
    @AllArgsConstructor
    private static class Message {
        private String role;
        private String content;
    }

    @Data
    @AllArgsConstructor
    private static class ChatRequest {
        private String model;
        private Message[] messages;
    }


    public String analyzeReview(String reviewText) {

        String prompt = """
                Analyze this product review from a tester.

                1. Summarize the review in 3–5 sentences.
                2. Identify the main emotions.
                3. Score 1–10: quality, usability, satisfaction.
                4. Strengths and weaknesses.
                5. One-sentence final verdict.

                Review:
                """ + reviewText;

        ChatRequest request = new ChatRequest(
                "gpt-4o",
                new Message[]{
                        new Message("system", "You are an expert product-review evaluator."),
                        new Message("user", prompt)
                }
        );

        return webClient.post()
                .uri("/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .map(this::extractChatContent)
                .block();
    }

    private String extractChatContent(String json) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(json);
            return node.get("choices").get(0).get("message").get("content").asText();

        } catch (Exception e) {
            return "Parsing failed: " + e.getMessage() + "\nRaw JSON:\n" + json;
        }
    }
}
