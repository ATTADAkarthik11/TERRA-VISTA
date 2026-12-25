
package com.terravista.terra_vista.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public GeminiService() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();

        this.objectMapper = new ObjectMapper();
    }

    public String askGemini(String question) {

        try {
            String prompt =
                    "You are Terra Farm AI, an agricultural assistant. " +
                    "Help Indian farmers with crop selection, seeds, soil, " +
                    "fertilizers, irrigation, seasons and pest management. " +
                    "Give clear, practical answers in simple language. " +
                    "Do not invent pesticide dosages or unsafe chemical advice. " +
                    "Recommend soil testing and local agricultural expert " +
                    "guidance where needed. Clearly mention uncertainty.\n\n" +
                    "Farmer's question: " + question;

            Map<String, Object> requestBody = Map.of(
                    "contents", List.of(
                            Map.of(
                                    "parts", List.of(
                                            Map.of("text", prompt)
                                    )
                            )
                    )
            );

            String jsonBody = objectMapper.writeValueAsString(requestBody);

            String apiUrl =
                    "https://generativelanguage.googleapis.com/v1beta/models/" +
                    		"gemini-3.5-flash-lite:generateContent";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json")
                    .header("x-goog-api-key", apiKey)
                    .timeout(Duration.ofSeconds(60))
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Gemini API error: " + response.statusCode()
                );
            }

            JsonNode root = objectMapper.readTree(response.body());

            JsonNode textNode = root.path("candidates")
                    .path(0)
                    .path("content")
                    .path("parts")
                    .path(0)
                    .path("text");

            if (textNode.isMissingNode()) {
                throw new RuntimeException("Gemini returned an empty response.");
            }

            return textNode.asText();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Gemini request was interrupted.", e);

        } catch (Exception e) {
            throw new RuntimeException("Unable to contact Gemini AI.", e);
        }
    }
}

