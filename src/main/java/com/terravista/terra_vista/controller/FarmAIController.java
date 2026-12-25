
package com.terravista.terra_vista.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.terravista.terra_vista.service.GeminiService;

@Controller
public class FarmAIController {

    private final GeminiService geminiService;

    public FarmAIController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/farm-ai")
    public String farmAI() {
        return "farm-ai";
    }

    @PostMapping("/api/farm-ai/chat")
    @ResponseBody
    public ResponseEntity<Map<String, String>> chat(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");

        if (question == null || question.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Please enter your question."));
        }

        if (question.length() > 2000) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Question is too long."));
        }

        try {
            String answer = geminiService.askGemini(question);

            return ResponseEntity.ok(
                    Map.of("answer", answer)
            );

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body(Map.of(
                            "error",
                            "AI service is temporarily unavailable. Please try again."
                    ));
        }
    }
}
